package br.com.senain116;

import br.com.senain116.Service.ViaCEPService;
import br.com.senain116.exception.CEPInvalidoException;
import br.com.senain116.exception.CEPNotFoundException;
import br.com.senain116.exception.ViaCEPIndisponivelException;
import br.com.senain116.model.Endereco;

import java.util.Scanner;

public class ConsultarCEPReSTApplication {

    public static void main(String[] args) {
        ViaCEPService service = new ViaCEPService();

        // Modo nao-interativo: mvn exec:java -Dexec.args="01001000 30140071"
        if (args.length > 0) {
            for (String cep : args) {
                consultarEImprimir(service, cep);
            }
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Consulta de CEP (ViaCEP) ===");
        System.out.println("Digite um CEP ou ENTER para sair.");

        while (true) {
            System.out.print("\nCEP: ");
            if (!sc.hasNextLine()) {
                break;
            }
            String cep = sc.nextLine().trim();
            if (cep.isEmpty() || cep.equalsIgnoreCase("sair")) {
                break;
            }
            consultarEImprimir(service, cep);
        }
        System.out.println("Ate mais!");
    }

    private static void consultarEImprimir(ViaCEPService service, String cep) {
        try {
            Endereco endereco = service.buscar(cep);
            System.out.println();
            System.out.println(endereco);
        } catch (CEPInvalidoException | CEPNotFoundException e) {
            System.out.println("[erro] " + e.getMessage());
        } catch (ViaCEPIndisponivelException e) {
            System.out.println("[falha de conexao] " + e.getMessage());
        }
    }
}
