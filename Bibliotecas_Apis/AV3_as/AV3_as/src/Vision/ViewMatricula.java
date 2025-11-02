package Vision;

import Controller.ControllerMatricula;
import java.util.Scanner;

public class ViewMatricula {

    public ControllerMatricula controlador;
    public Scanner captura = new Scanner(System.in);

    public ViewMatricula(ControllerMatricula controlador) {
        this.controlador = controlador;
    }

    public void matricular() {
        System.out.println("Digite o número de ID do estudante".toLowerCase());
        int id = captura.nextInt();
        captura.nextLine();
        System.out.println("Digite o nome da disciplina que o estudante quer se alistar.".toLowerCase());
        String disciplina = captura.nextLine();
        controlador.matricularAluno(id, disciplina);
    }

    public void listarDisciplinas() {
        System.out.println("Digite o número de ID do estudante".toLowerCase());
        int id = captura.nextInt();
        controlador.listarDisciplinas(id);
    }

    public void removerDisciplina() {
        System.out.println("Digite o número de ID do estudante".toLowerCase());
        int id = captura.nextInt();
        captura.nextLine();
        System.out.println("Digite o nome da disciplina que deseja a retirada".toLowerCase());
        String nomeDisciplina = captura.nextLine();
        controlador.removerDisciplina(id, nomeDisciplina);
    }
}
