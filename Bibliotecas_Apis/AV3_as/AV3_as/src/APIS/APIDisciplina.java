package APIS;

import java.util.List;
import ms.JsonParser;
import Entidades_Model.EntidadeDisciplina;
import ms.ServicoDeDisciplina;

public class APIDisciplina {

    private ServicoDeDisciplina servico = new ServicoDeDisciplina();
    private JsonParser parser = new JsonParser();
    private List<EntidadeDisciplina> listaEntidadeDisciplinas;

    // Método para carregar dados dinamicamente
    public void carregarDados() {
        try {
            String jsonResposta = servico.obterDadosDisciplinaComoJson();
            listaEntidadeDisciplinas = parser.parse2(jsonResposta);
        } catch (Exception e) {
            System.err.println("Erro ao carregar dados das disciplinas: " + e.getMessage());
            listaEntidadeDisciplinas = List.of(); // Inicializa com lista vazia para evitar NullPointerException
        }
    }

    // Retorna a lista de disciplinas
    public List<EntidadeDisciplina> devolverListaDisciplina() {
        if (listaEntidadeDisciplinas == null) {
            carregarDados();
        }
        return listaEntidadeDisciplinas;
    }

    // Método para debug ou exibição (opcional)
    public void printarDisciplinas() {
        if (listaEntidadeDisciplinas == null) {
            carregarDados();
        }
        for (EntidadeDisciplina entidadeDisciplina : listaEntidadeDisciplinas) {
            System.out.println(entidadeDisciplina);
        }
    }
}