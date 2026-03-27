package br.com.senain116;


import br.com.senain116.Service.ViaCEPService;
import br.com.senain116.model.Endereco;

import java.util.Scanner;

public class ConsultarCEPReSTApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o seu CEP: ");
        String cep = sc.next();

        Endereco endereco = ViaCEPService.consultarCEP(cep);
        //System.out.println("Rua: " + endereco.getLogradouro());
        System.out.println(endereco);
    }
}
