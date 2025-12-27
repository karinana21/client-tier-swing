package api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import model.Transaksi;

public class TransaksiApiClient {

    private static final String BASE_URL =
            "http://localhost/application-tier-php/public/transaksi";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public List<Transaksi> findAll() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        ApiResponse<List<Transaksi>> apiResp =
            gson.fromJson(
                response.body(),
                new TypeToken<ApiResponse<List<Transaksi>>>(){}.getType()
            );

        if (!apiResp.success) {
            throw new Exception(apiResp.message);
        }

        return apiResp.data;

    }

    public void create(Transaksi t) throws Exception {
        String json = gson.toJson(t);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        handleResponse(response);
    }

    private static class ApiResponse<T> {
        boolean success;
        T data;
        String message;
    }

    private void handleResponse(HttpResponse<String> response) throws Exception {
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new RuntimeException(
                    "HTTP " + response.statusCode() + ": " + response.body());
        }

        ApiResponse<?> apiResp =
                gson.fromJson(response.body(), ApiResponse.class);

        if (!apiResp.success)
            throw new Exception(apiResp.message);
    }
}
