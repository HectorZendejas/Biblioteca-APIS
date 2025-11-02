package ms;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import Entidades_Model.EntidadeEstudante;

// Classe para a lógica de comunicação com o serviço de estudantes
public class ServicoDeEstudante {

    // Endpoint do microsserviço de estudantes
    private final String endpoint = "https://rmi6vdpsq8.execute-api.us-east-2.amazonaws.com/msAluno";

    // Cliente HTTP para enviar solicitações
    private final HttpClient client = HttpClient.newHttpClient();

    // Parser para converter a resposta JSON em objetos Estudante
    private final JsonParser parser = new JsonParser();

    public String obterDadosEstudantesComoJson() {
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

    public List<EntidadeEstudante> obterEstudantes() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return parser.parse(response.body());
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }
}
