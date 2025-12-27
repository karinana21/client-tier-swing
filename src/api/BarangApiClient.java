package api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import model.Barang;

public class BarangApiClient {

    private static final String BASE_URL ="http://localhost/application-tier-php/public/barang";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    /* ================= GET ALL ================= */
    public List<Barang> findAll() throws Exception {
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL))
            .GET()
            .build();

    HttpResponse<String> response =
            client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() != 200) {
        throw new RuntimeException("HTTP Error: " + response.statusCode());
    }

    ApiResponse<List<Barang>> apiResp =
            gson.fromJson(
                    response.body(),
                    new TypeToken<ApiResponse<List<Barang>>>() {}.getType()
            );

    if (!apiResp.success) {
        throw new RuntimeException(apiResp.message);
    }

    return apiResp.data;
}


    /* ================= CREATE ================= */
    public void create(Barang b) throws Exception {
        String json = gson.toJson(b);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        handleResponse(response);
    }

    /* ================= UPDATE ================= */
    public void update(Barang b) throws Exception {
        HashMap<String, Object> body = new HashMap<>();
        body.put("kode_barang", b.getKodeBarang());
        body.put("nama_barang", b.getNamaBarang());
        body.put("kategori", b.getKategori());
        body.put("stok", b.getStok());
        body.put("harga", b.getHarga());

        String json = gson.toJson(body);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + b.getId()))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        handleResponse(response);
    }

    /* ================= DELETE ================= */
    public void delete(int id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        handleResponse(response);
    }

    /* ================= RESPONSE ================= */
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

        if (response.body() == null || response.body().isEmpty())
            return;

        ApiResponse<?> apiResp =
                gson.fromJson(response.body(), ApiResponse.class);

        if (apiResp != null && !apiResp.success)
            throw new Exception(apiResp.message);
    }
}
