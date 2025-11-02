package Controller;

import Entidades_Model.EntidadeEstudante;
import Entidades_Model.EntidadeDisciplina;
import Entidades_Model.EntidadeMatricula;
import Vision.ViewMatricula;

import java.util.List;

public class ControllerMatricula {
    private EntidadeMatricula entidadeMatricula;
    private  ViewMatricula viewMatricula;
    public ControllerMatricula(List<EntidadeEstudante> alunos, List<EntidadeDisciplina> disciplinas) {
        this.entidadeMatricula = new EntidadeMatricula(alunos, disciplinas);
        this.viewMatricula = new ViewMatricula(this);
    }

    // Método para matricular um aluno em um curso
    public void matricularAluno(int id, String nomeCurso) {
        entidadeMatricula.matricular(id, nomeCurso);
    }

    // Método para listar as disciplinas de um aluno
    public void listarDisciplinas(int id) {
        entidadeMatricula.listarDisciplinas(id);
    }

    // Método para remover uma disciplina da matrícula de um aluno
    public void removerDisciplina(int id, String nomeCurso) {
        entidadeMatricula.removerDisciplina(id, nomeCurso);
    }
}
