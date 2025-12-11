package org.example;

import java.net.http.*;
import java.net.URI;
import java.io.IOException;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

public class CryptoApp {

    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce el nombre o símbolo de la criptomoneda: ");
        String input = scanner.nextLine().trim().toLowerCase();

        String url = "https://api.coinlore.net/api/tickers/";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        // Convertimos la respuesta HTTP en un objeto JSON
        JSONObject json = new JSONObject(response.body());

        // Obtenemos el arreglo "data" que contiene todas las criptomonedas
        JSONArray data = json.getJSONArray("data");

        boolean found = false;

        // Recorremos cada criptomoneda
        for (int i = 0; i < data.length(); i++) {
            JSONObject coin = data.getJSONObject(i); // Obtenemos la criptomoneda

            // Extraemos el nombre y símbolo de la moneda y los convertimos a minúsculas
            String name = coin.getString("name").toLowerCase();
            String symbol = coin.getString("symbol").toLowerCase();

            if (name.equals(input) || symbol.equals(input)) {  // Si el nombre o símbolo coinciden con la entrada por teclado
                found = true;

                //Más info
                double price = coin.getDouble("price_usd");
                int rank = coin.getInt("rank");
                double change24h = coin.getDouble("percent_change_24h");

                // Determinamos el indicador de subida o bajada
                String indicator;
                if (change24h >= 0) {
                    indicator = "↑ +"; // Subida o sin cambio
                } else {
                    indicator = "↓ "; // Bajada
                }

                System.out.println(" - Info - ");
                System.out.println("Nombre: " + coin.getString("name"));
                System.out.println("Símbolo: " + coin.getString("symbol"));
                System.out.println("Precio USD: $" + price);
                System.out.println("Ranking: " + rank);
                System.out.println("Variación 24h: " + indicator + change24h + "%");
                break;
            }
        }

        if (!found) {
            System.out.println("Moneda no encontrada.");
        }

        scanner.close();
    }
}
