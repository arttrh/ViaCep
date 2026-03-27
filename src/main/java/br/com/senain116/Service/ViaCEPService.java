package br.com.senain116.Service;

import br.com.senain116.exception.CEPNotFoundException;
import br.com.senain116.model.Endereco;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.http.client.fluent.Request;

import java.io.IOException;

public class ViaCEPService {

    public static Endereco consultarCEP(String cep) {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        try {
            String jsonResponse = Request.Get(url)
                    .connectTimeout(10000)
                    .socketTimeout(10000)
                    .execute()
                    .returnContent()
                    .asString();

            JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
            if (jsonObject.has("erro") && jsonObject.get("erro").getAsBoolean()){
                throw new CEPNotFoundException("Este cep nao existe!!");

            }

            Gson gson = new Gson();

            return gson.fromJson(jsonResponse, Endereco.class);
        } catch (IOException e) {
            System.out.println("Erro de I/O: " + e.getMessage());
            throw new RuntimeException("Este cep nao existe!!");
        }
    }
}
