package Model;

import Entidades_Model.EntidadeDisciplina;

public abstract class Disciplina {

    public abstract EntidadeDisciplina encontraDisiciplinaNome(String nome);
    public abstract EntidadeDisciplina encontraDisiciplinaCurso(String curso);
    public abstract void exibirDisciplina();

    public Disciplina(int ID, String curso, String nome) {
        this.ID = ID;
        this.curso = curso;
        this.nome = nome;
    }

    private int ID;
    private String curso;
    private String nome;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "ID=" + getID() +
                ", curso='" + getCurso() + '\'' +
                ", nome='" + getNome() + '\'' +
                '}';
    }
}
