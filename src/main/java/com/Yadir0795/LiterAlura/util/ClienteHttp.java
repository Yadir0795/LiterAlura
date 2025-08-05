package com.Yadir0795.LiterAlura.util;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class ClienteHttp {

    public String ApiConexion(String urlApi) {
        System.out.println("Entrando a ApiConexion");
        System.out.println("URL llamada: " + urlApi);

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlApi))
                    .header("User-Agent", "Mozilla/5.0")  // <- Importante para evitar bloqueos
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Código HTTP: " + response.statusCode());
            System.out.println("JSON recibido:");
            //System.out.println(response.body());

            if (response.statusCode() == 200) {
                return response.body();
            } else {
                System.err.println("❌ Error: respuesta HTTP no fue 200 OK");
                return null;
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("❌ Error en la conexión HTTP: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}


