package br.com.senain116;

import br.com.senain116.Service.ViaCEPService;
import br.com.senain116.exception.CEPInvalidoException;
import br.com.senain116.exception.CEPNotFoundException;
import br.com.senain116.exception.ViaCEPIndisponivelException;
import br.com.senain116.model.Endereco;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Sobe um ViaCEP de mentira em localhost, entao os testes rodam sem internet.
 */
class ViaCEPServiceTest {

    private static HttpServer server;
    private static ViaCEPService service;

    private static final String JSON_OK = """
            {
              "cep": "01001-000",
              "logradouro": "Praca da Se",
              "complemento": "lado impar",
              "unidade": "",
              "bairro": "Se",
              "localidade": "Sao Paulo",
              "uf": "SP",
              "estado": "Sao Paulo",
              "regiao": "Sudeste",
              "ibge": "3550308",
              "gia": "1004",
              "ddd": "11",
              "siafi": "7107"
            }""";

    @BeforeAll
    static void subirServidor() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);

        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String corpo;
            int status = 200;

            if (path.equals("/01001000/json/")) {
                corpo = JSON_OK;
            } else if (path.equals("/99999999/json/")) {
                // O ViaCEP devolve o "erro" como string, nao como boolean.
                corpo = """
                        {"erro": "true"}""";
            } else if (path.equals("/00000000/json/")) {
                status = 400;
                corpo = "";
            } else {
                status = 500;
                corpo = "";
            }

            byte[] bytes = corpo.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            if (bytes.length > 0) {
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(bytes);
                }
            }
        });

        server.start();
        service = new ViaCEPService("http://127.0.0.1:" + server.getAddress().getPort());
    }

    @AfterAll
    static void derrubarServidor() {
        server.stop(0);
    }

    @Test
    void normalizaCepComPontuacao() {
        assertEquals("01001000", ViaCEPService.normalizar("01001-000"));
        assertEquals("01001000", ViaCEPService.normalizar(" 01001000 "));
        assertEquals("01001000", ViaCEPService.normalizar("01.001-000"));
    }

    @Test
    void rejeitaCepComTamanhoErrado() {
        assertThrows(CEPInvalidoException.class, () -> ViaCEPService.normalizar("123"));
        assertThrows(CEPInvalidoException.class, () -> ViaCEPService.normalizar("010010001"));
        assertThrows(CEPInvalidoException.class, () -> ViaCEPService.normalizar("abcdefgh"));
        assertThrows(CEPInvalidoException.class, () -> ViaCEPService.normalizar(null));
    }

    @Test
    void buscaCepValidoEPreencheOEndereco() {
        Endereco endereco = service.buscar("01001-000");

        assertEquals("01001-000", endereco.getCep());
        assertEquals("Praca da Se", endereco.getLogradouro());
        assertEquals("Se", endereco.getBairro());
        assertEquals("Sao Paulo", endereco.getLocalidade());
        assertEquals("SP", endereco.getUf());
        assertEquals("Sudeste", endereco.getRegiao());
    }

    @Test
    void cepInexistenteViraCEPNotFound() {
        // A API devolve 200 com {"erro": "true"}.
        assertThrows(CEPNotFoundException.class, () -> service.buscar("99999999"));
    }

    @Test
    void resposta400TambemViraCEPNotFound() {
        assertThrows(CEPNotFoundException.class, () -> service.buscar("00000000"));
    }

    @Test
    void erroDoServidorViraIndisponivel() {
        assertThrows(ViaCEPIndisponivelException.class, () -> service.buscar("12345678"));
    }

    @Test
    void toStringNaoQuebraComCamposVazios() {
        String texto = service.buscar("01001000").toString();
        // "unidade" veio vazio no JSON e deve aparecer como traco.
        assertEquals(true, texto.contains("Unidade.....: -"));
        assertEquals(true, texto.contains("Cidade......: Sao Paulo"));
    }
}
