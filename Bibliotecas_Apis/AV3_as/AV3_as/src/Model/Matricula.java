package Model;

import Entidades_Model.EntidadeEstudante;
import Entidades_Model.EntidadeDisciplina;

import java.util.List;

public abstract class Matricula {

    public abstract void matricular(int id, String nomeCurso);
    public abstract void listarDisciplinas(int id);
    public abstract void removerDisciplina(int id, String nomeCurso);

    public Matricula(List<EntidadeEstudante> alunos, List<EntidadeDisciplina> disciplinas) {
        this.alunos = alunos;
        this.disciplinas = disciplinas;
    }

    private List<EntidadeEstudante> alunos;
    private List<EntidadeDisciplina> disciplinas;
    private Disciplina[] arrayDisciplina = new Disciplina[10];
    private int indice = 0;

    public List<EntidadeEstudante> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<EntidadeEstudante> alunos) {
        this.alunos = alunos;
    }

    public List<EntidadeDisciplina> getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(List<EntidadeDisciplina> disciplinas) {
        this.disciplinas = disciplinas;
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
    }

    public Disciplina[] getArrayDisciplina() {
        return arrayDisciplina;
    }

    public void setArrayDisciplina(Disciplina[] arrayDisciplina) {
        this.arrayDisciplina = arrayDisciplina;
    }
}
