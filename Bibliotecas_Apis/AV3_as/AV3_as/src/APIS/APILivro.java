package APIS;

import Entidades_Model.EntidadeLivro;
import ms.JsonParser;
import ms.ServicoDeLivro;

import java.util.List;

public class APILivro {

    private ServicoDeLivro servicoLivro = new ServicoDeLivro();
    private JsonParser parser = new JsonParser();
    private List<EntidadeLivro> listaImplementadoreLivros;

    // Método para carregar dados dinamicamente
    public void carregarDados() {
        try {
            String jsonResposta = servicoLivro.obterDadosLivroComoJson();
            listaImplementadoreLivros = parser.parse3(jsonResposta);
        } catch (Exception e) {
            System.err.println("Erro ao carregar dados dos livros: " + e.getMessage());
            listaImplementadoreLivros = List.of();
        }
    }

    // Retorna a lista de livros
    public List<EntidadeLivro> devolverListaLivros() {
        if (listaImplementadoreLivros == null) {
            carregarDados();
        }
        return listaImplementadoreLivros;
    }

    // Método para debug ou exibição (opcional)
    public void printarLivros() {
        if (listaImplementadoreLivros == null) {
            carregarDados();
        }
        for (EntidadeLivro entidadeLivro : listaImplementadoreLivros) {
            System.out.println(entidadeLivro);
        }
    }
}
