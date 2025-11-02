package APIS;

import java.util.List;
import ms.JsonParser;
import ms.ServicoDeEstudante;
import Entidades_Model.EntidadeEstudante;

public class APIEstudante {

    private ServicoDeEstudante servico = new ServicoDeEstudante();
    private JsonParser parser = new JsonParser();
    private List<EntidadeEstudante> listaEstudantes;

    // Método para carregar dados dinamicamente
    public void carregarDados() {
        try {
            String jsonResposta = servico.obterDadosEstudantesComoJson();
            listaEstudantes = parser.parse(jsonResposta);
        } catch (Exception e) {
            System.err.println("Erro ao carregar dados dos estudantes: " + e.getMessage());
            listaEstudantes = List.of(); // Inicializa com lista vazia para evitar NullPointerException
        }
    }


    public List<EntidadeEstudante> returnListaEstudantes() {
        if (listaEstudantes == null) {
            carregarDados();
        }
        return listaEstudantes;
    }


    public void printarEstudantes() {
        if (listaEstudantes == null) {
            carregarDados();
        }
        for (EntidadeEstudante entidadeEstudante : listaEstudantes) {
            System.out.println(entidadeEstudante);
        }
    }
}
