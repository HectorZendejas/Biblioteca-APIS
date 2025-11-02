package Vision;

import Controller.ControllerDisciplina;

import java.util.Scanner;

public class ViewDisciplina {

    private ControllerDisciplina controlador;
    private Scanner captura = new Scanner(System.in);

    public ViewDisciplina(ControllerDisciplina controlador) {
        this.controlador = controlador;
    }

    public void exibirDetalheDisciplina(String nome) {
        // Implementação do método para exibir detalhes de uma disciplina
    }

    public void listarDisciplinas() {
        // Implementação do método de listagem de disciplinas
    }
}
