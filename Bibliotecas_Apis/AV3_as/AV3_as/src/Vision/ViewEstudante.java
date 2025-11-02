package Vision;

import Controller.ControllerEstudante;
import Model.Aluno;

import java.util.Scanner;

public class ViewEstudante {

    private ControllerEstudante controllerEstudante;
    private Scanner captura = new Scanner(System.in);

    public ViewEstudante(ControllerEstudante controllerEstudante) {
        this.controllerEstudante = controllerEstudante;
    }

    public void exibeDetalhesEstudante(Aluno alunoImplementador) {
        System.out.println(alunoImplementador);
    }

    public void iniciarProcuraCurso(String curso) {
        controllerEstudante.procuraCurso(curso);
    }

    public void iniciarProcuraId() {
        System.out.println("Digite o número do ID");
        controllerEstudante.procuraID(captura.nextInt());
    }
}
