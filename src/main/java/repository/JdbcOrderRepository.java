package repository;

import model.Order;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author user
 */
public class JdbcOrderRepository implements OrderRepository {

    private static final String API_URL = "http://localhost:8080/api/pesanan";
    private final HttpClient client;

    public JdbcOrderRepository() {
        this.client = HttpClient.newHttpClient();
    }

    @Override
    public void simpan(Order order) throws Exception {
        String json = String.format(
                "{\"nama\":\"%s\",\"levelPedas\":\"%s\",\"topping\":\"%s\",\"totalHarga\":%d}",
                escapeJson(order.getNama()),
                escapeJson(order.getLevelPedas()),
                escapeJson(order.getTopping()),
                order.getTotalHarga()
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new RuntimeException("Gagal menyimpan pesanan ke API. Status: "
                    + response.statusCode() + " - " + response.body());
        }
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
