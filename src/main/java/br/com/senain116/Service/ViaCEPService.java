package br.com.senain116.Service;

import br.com.senain116.exception.CEPInvalidoException;
import br.com.senain116.exception.CEPNotFoundException;
import br.com.senain116.exception.ViaCEPIndisponivelException;
import br.com.senain116.model.Endereco;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.fluent.Executor;
import org.apache.http.client.fluent.Request;
import org.apache.http.impl.client.HttpClientBuilder;

import java.io.IOException;

public class ViaCEPService {

    private static final String URL_PADRAO = "https://viacep.com.br/ws";
    private static final int TIMEOUT_MS = 10000;

    /**
     * Executor proprio (em vez do default do fluent-hc) para que o cliente
     * respeite as propriedades de proxy da JVM -- necessario em redes corporativas.
     */
    private static final Executor EXECUTOR =
            Executor.newInstance(HttpClientBuilder.create().useSystemProperties().build());

    private final String baseUrl;
    private final Gson gson = new Gson();

    public ViaCEPService() {
        this(URL_PADRAO);
    }

    /** Permite apontar para outra base (usado nos testes). */
    public ViaCEPService(String baseUrl) {
        this.baseUrl = baseUrl.endsWith("/")
                ? baseUrl.substring(0, baseUrl.length() - 1)
                : baseUrl;
    }

    /**
     * Remove tudo que nao for digito e valida o tamanho.
     * Aceita tanto "01001000" quanto "01001-000".
     */
    public static String normalizar(String cep) {
        if (cep == null) {
            throw new CEPInvalidoException("CEP nao informado!");
        }
        String apenasDigitos = cep.replaceAll("\\D", "");
        if (apenasDigitos.length() != 8) {
            throw new CEPInvalidoException(
                    "CEP deve ter 8 digitos (recebido: '" + cep + "')!"
            );
        }
        return apenasDigitos;
    }

    public Endereco buscar(String cep) {
        String cepNormalizado = normalizar(cep);
        String url = baseUrl + "/" + cepNormalizado + "/json/";

        String jsonResponse;
        try {
            jsonResponse = EXECUTOR.execute(
                            Request.Get(url)
                                    .connectTimeout(TIMEOUT_MS)
                                    .socketTimeout(TIMEOUT_MS))
                    .returnContent()
                    .asString();
        } catch (HttpResponseException e) {
            // 400 = CEP fora do formato aceito pela API; 404 = rota inexistente.
            if (e.getStatusCode() == 400 || e.getStatusCode() == 404) {
                throw new CEPNotFoundException("CEP " + cepNormalizado + " nao encontrado!", e);
            }
            throw new ViaCEPIndisponivelException(
                    "ViaCEP respondeu com HTTP " + e.getStatusCode() + "!", e
            );
        } catch (IOException e) {
            throw new ViaCEPIndisponivelException(
                    "Nao foi possivel falar com o ViaCEP: " + e.getMessage(), e
            );
        }

        JsonObject jsonObject;
        try {
            jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
        } catch (JsonSyntaxException | IllegalStateException e) {
            throw new ViaCEPIndisponivelException("Resposta do ViaCEP nao e um JSON valido!", e);
        }

        // A API devolve HTTP 200 com {"erro": true} quando o CEP nao existe.
        if (jsonObject.has("erro") && jsonObject.get("erro").getAsBoolean()) {
            throw new CEPNotFoundException("CEP " + cepNormalizado + " nao encontrado!");
        }

        return gson.fromJson(jsonObject, Endereco.class);
    }

    /** Atalho estatico, mantido para nao quebrar quem ja chamava assim. */
    public static Endereco consultarCEP(String cep) {
        return new ViaCEPService().buscar(cep);
    }
}
