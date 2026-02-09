package br.com.conversor;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConversorMoeda {

    private static final String API_KEY = "1adfb8e66f7889dd72b1a31b";
    private static final String URL_BASE = "https://v6.exchangerate-api.com/v6/";

    public static double converter(String origem, String destino, double valor) {
        try {
            String url = URL_BASE + API_KEY + "/pair/" + origem + "/" + destino;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonElement elemento = JsonParser.parseString(response.body());
            JsonObject json = elemento.getAsJsonObject();

            double taxa = json.get("conversion_rate").getAsDouble();

            return valor * taxa;

        } catch (Exception e) {
            System.out.println("Erro ao realizar a conversão.");
            return 0;
        }
    }
}
