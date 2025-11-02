package Entidades_Model;

import Model.Aluno;
import Model.Biblioteca;
import Model.Livro;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EntidadeBiblioteca extends Biblioteca {
    private final Map<Integer, List<Livro>> reservas; // Mapeia IDs de alunos para livros reservados
    private final List<EntidadeEstudante> alunos;
    private final List<EntidadeLivro> livros;

    public EntidadeBiblioteca(List<EntidadeEstudante> alunos, List<EntidadeLivro> livros) {
        super(alunos, livros);
        this.alunos = alunos;
        this.livros = livros;
        this.reservas = new HashMap<>();
    }

    @Override
    public void reservarLivros(int ID, String nomeLivro) {
        Aluno aluno = buscarAlunoPorId(ID);
        if (aluno == null || !"Ativo".equals(aluno.getStatus())) {
            System.out.println("Aluno não encontrado ou não está ativo: ID " + ID);
            return;
        }

        Livro livro = buscarLivroPorTitulo(nomeLivro);
        if (livro == null || !livro.isStatus()) {
            System.out.println("Livro não encontrado ou já reservado: " + nomeLivro);
            return;
        }

        livro.setStatus(false); // Marca o livro como reservado
        reservas.computeIfAbsent(ID, k -> new ArrayList<>()).add(livro); // Adiciona a reserva
        System.out.println("Livro reservado com sucesso: " + nomeLivro);
    }

    @Override
    public void listarLivros(int id) {
        List<Livro> livrosReservados = reservas.get(id);
        if (livrosReservados == null || livrosReservados.isEmpty()) {
            System.out.println("Nenhum livro reservado para o aluno com ID: " + id);
        } else {
            livrosReservados.forEach(System.out::println);
        }
    }

    @Override
    public void cancelarReserva(int id, String nomeLivro) {
        List<Livro> livrosReservados = reservas.get(id);
        if (livrosReservados == null || livrosReservados.isEmpty()) {
            System.out.println("Nenhum livro reservado para o aluno com ID: " + id);
            return;
        }

        boolean foiRemovido = livrosReservados.removeIf(livro -> nomeLivro.equals(livro.getTitulo()));
        if (foiRemovido) {
            Livro livro = buscarLivroPorTitulo(nomeLivro);
            if (livro != null) {
                livro.setStatus(true); // Torna o livro disponível novamente
                System.out.println("Reserva do livro cancelada: " + nomeLivro);
            } else {
                System.out.println("Erro: Livro não encontrado no sistema: " + nomeLivro);
            }
        } else {
            System.out.println("Livro não encontrado entre as reservas: " + nomeLivro);
        }
    }

    private Aluno buscarAlunoPorId(int id) {
        return alunos.stream()
                .filter(aluno -> aluno.getID() == id)
                .findFirst()
                .orElse(null);
    }

    private Livro buscarLivroPorTitulo(String titulo) {
        return livros.stream()
                .filter(livro -> titulo.equals(livro.getTitulo()))
                .findFirst()
                .orElse(null);
    }
}
