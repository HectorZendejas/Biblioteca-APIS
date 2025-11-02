package Entidades_Model;

import Model.Livro;

public class EntidadeLivro extends Livro {

    @Override
    public void exibirDetalhes() {
        System.out.println(this); // Chama o método toString para exibir os detalhes
    }
    @Override
    public EntidadeLivro buscaTitulo(String titulo) {
        if (super.getTitulo().equals(titulo)) {
            return this; // Retorna o próprio livro se o título for igual
        }
        return null; // Retorna null se não houver correspondência
    }

    // Construtor que inicializa os atributos herdados
    public EntidadeLivro(int id, String titulo, String autor, int ano, boolean status) {
        super(id, titulo, autor, ano, status);
    }
}
