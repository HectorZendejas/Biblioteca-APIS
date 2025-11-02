package Entidades_Model;

import Model.Disciplina;

public class EntidadeDisciplina extends Disciplina {
    // Construtor que inicializa os atributos herdados
    public EntidadeDisciplina(int id, String curso, String nome) {
        super(id, curso, nome); // Chama o construtor da superclasse
    }

    // Verifica se o nome da disciplina corresponde ao nome fornecido
    public EntidadeDisciplina encontraDisiciplinaNome(String nome) {
        if (super.getNome().equals(nome)) {
            return this; // Retorna a própria disciplina se o nome for igual
        }
        return null; // Retorna null se não houver correspondência
    }

    // Verifica se o curso da disciplina corresponde ao curso fornecido
    @Override
    public EntidadeDisciplina encontraDisiciplinaCurso(String curso) {
        if (super.getCurso().equals(curso)) {
            return this; // Retorna a própria disciplina se o curso for igual
        }
        return null; // Retorna null se não houver correspondência
    }

    // Exibe os detalhes da disciplina
    @Override
    public void exibirDisciplina() {
        System.out.println(this); // Chama o método toString para exibir os detalhes
    }
}