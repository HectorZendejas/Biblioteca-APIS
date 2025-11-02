package Model;

import Entidades_Model.EntidadeEstudante;
import Entidades_Model.EntidadeLivro;

import java.util.List;

public abstract class Biblioteca {

    public abstract void reservarLivros(int id, String nomeLivro);
    public abstract void listarLivros(int id);
    public abstract void cancelarReserva(int id, String nomeLivro);

    public Biblioteca(List<EntidadeEstudante> estudantes, List<EntidadeLivro> livros) {
        this.estudantes = estudantes;
        this.livros = livros;
    }

    private List<EntidadeLivro> livros;
    private List<EntidadeEstudante> estudantes;

    public List<EntidadeEstudante> getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(List<EntidadeEstudante> estudantes) {
        this.estudantes = estudantes;
    }

    public List<EntidadeLivro> getLivros() {
        return livros;
    }

    public void setLivros(List<EntidadeLivro> livros) {
        this.livros = livros;
    }
}
