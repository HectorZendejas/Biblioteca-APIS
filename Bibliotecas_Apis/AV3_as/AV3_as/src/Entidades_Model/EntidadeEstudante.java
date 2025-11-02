// Pacote que implementa métodos específicos para alunos
package Entidades_Model;

import Model.Aluno;

public class EntidadeEstudante extends Aluno {

    // Construtor que inicializa os atributos herdados
    public EntidadeEstudante(int id, String nome, String curso, String modalidade, String status) {
        super(id, nome, curso, modalidade, status);
    }

    // Verifica se o curso do aluno corresponde ao curso fornecido
    public Aluno buscarPorCurso(String cursoProcurado) {
        if (cursoProcurado != null && cursoProcurado.equals(super.getCurso())) {
            return this; // Retorna o próprio aluno se o curso for igual
        }
        return null; // Retorna null se não houver correspondência
    }

    // Verifica se o ID do aluno corresponde ao ID fornecido
    public Aluno buscarPorId(Integer idProcurado) {
        if (idProcurado != null && idProcurado.equals(super.getID())) {
            return this; // Retorna o próprio aluno se o ID for igual
        }
        return null; // Retorna null se não houver correspondência
    }

    // Confirma se o aluno está ativo e matriculado presencialmente
    public Boolean ativoPresencial() {
        boolean modalidadePresencial = "Presencial".equals(super.getModalidade());
        boolean statusAtivo = "Ativo".equals(super.getStatus());

        // Retorna true apenas se ambas as condições forem verdadeiras
        return modalidadePresencial && statusAtivo;
    }
}
