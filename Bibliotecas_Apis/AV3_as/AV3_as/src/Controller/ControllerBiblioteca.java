package Controller;

import Entidades_Model.EntidadeBiblioteca;
import Entidades_Model.EntidadeEstudante;
import Entidades_Model.EntidadeLivro;
import Model.Livro;

import java.util.List;

public class ControllerBiblioteca {

    private EntidadeBiblioteca biblioteca;

    public ControllerBiblioteca(List<EntidadeEstudante> alunos, List<EntidadeLivro> livros) {
        this.biblioteca = new EntidadeBiblioteca(alunos, livros);
    }

    public void reservarLivros(int idAluno, String tituloLivro) {
        System.out.println("Processando reserva do livro '" + tituloLivro + "' para o aluno com ID: " + idAluno);
        biblioteca.reservarLivros(idAluno, tituloLivro);
    }

    public void listarLivros(int idAluno) {
        System.out.println("\nLivros reservados pelo aluno com ID: " + idAluno);
        biblioteca.listarLivros(idAluno);
    }

    public void cancelarReserva(int idAluno, String tituloLivro) {
        System.out.println("Cancelando reserva do livro '" + tituloLivro + "' para o aluno com ID: " + idAluno);
        biblioteca.cancelarReserva(idAluno, tituloLivro);
    }

    public void exibirTodosLivros() {
        System.out.println("\nTodos os livros cadastrados:");
        for (Livro livro : biblioteca.getLivros()) {
            System.out.println(livro);
        }
    }
}
