package Entidades_Model;

import Model.Aluno;
import Model.Matricula;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EntidadeMatricula extends Matricula {
    private final Map<Integer, List<EntidadeDisciplina>> disciplinaMatriculada = new HashMap<>();

    @Override
    public void matricular(int id, String nomeCurso) {
        Aluno aluno = super.getAlunos().stream()
                .filter(a -> a.getID() == id && a.ativoPresencial())
                .findFirst().orElse(null);

        if (aluno != null) {
            EntidadeDisciplina disciplina = super.getDisciplinas().stream()
                    .filter(d -> d.getNome().equals(nomeCurso) && d.getCurso().equals("História"))
                    .findFirst().orElse(null);

            if (disciplina != null && super.getIndice() < 10) {
                super.getArrayDisciplina()[super.getIndice()] = disciplina;
                super.setIndice(super.getIndice() + 1);
                disciplinaMatriculada.computeIfAbsent(id, k -> new ArrayList<>()).add(disciplina);
            } else {
                System.out.println(disciplina == null ? "Disciplina não encontrada." : "Limite atingido = 10 Disciplinas adicionadas");
            }
        }
    }

    @Override
    public void listarDisciplinas(int id) {
        List<EntidadeDisciplina> disciplinas = disciplinaMatriculada.get(id);
        if (disciplinas != null && !disciplinas.isEmpty()) {
            disciplinas.forEach(System.out::println);
        } else {
            System.out.println("Nenhuma disciplina encontrada para o aluno com ID: " + id);
        }
    }

    @Override
    public void removerDisciplina(int ID, String nomeCurso) {
        List<EntidadeDisciplina> disciplinas = disciplinaMatriculada.get(ID);
        if (disciplinas != null) {
            if (disciplinas.removeIf(d -> d.getNome().equals(nomeCurso))) {
                System.out.println("Disciplina removida: " + nomeCurso);
            } else {
                System.out.println("Disciplina não encontrada para remoção: " + nomeCurso);
            }
        } else {
            System.out.println("Nenhuma disciplina encontrada para o aluno com ID: " + ID);
        }
    }

    public EntidadeMatricula(List<EntidadeEstudante> alunos, List<EntidadeDisciplina> disciplinas) {
        super(alunos, disciplinas);
    }
}
