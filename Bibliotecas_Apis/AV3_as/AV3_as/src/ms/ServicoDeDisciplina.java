package ms;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import Entidades_Model.EntidadeDisciplina;

public class ServicoDeDisciplina {
    private final String endpoint = "https://sswfuybfs8.execute-api.us-east-2.amazonaws.com/disciplinaServico/msDisciplina";
    private final HttpClient client = HttpClient.newHttpClient();
    private final JsonParser parser = new JsonParser();
    public String obterDadosDisciplinaComoJson() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public List<EntidadeDisciplina> obterDisciplina() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return parser.parse2(response.body());
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }
}
