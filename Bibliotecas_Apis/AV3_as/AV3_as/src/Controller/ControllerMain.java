package Controller;

import APIS.APIEstudante;
import APIS.APIDisciplina;
import APIS.APILivro;
import Vision.ViewBiblioteca;
import Vision.ViewEstudante;
import Vision.ViewMatricula;

public class ControllerMain {
    private APIEstudante apiAluno = new APIEstudante();
    private APIDisciplina apiDisciplina = new APIDisciplina();
    private APILivro apiLivro = new APILivro();

    private ControllerEstudante controllerEstudante = new ControllerEstudante(apiAluno.returnListaEstudantes());
    private ControllerMatricula controllerMatricula = new ControllerMatricula(controllerEstudante.getListaDeEstudantes(), apiDisciplina.devolverListaDisciplina());
    private ControllerBiblioteca controllerBiblioteca = new ControllerBiblioteca(controllerEstudante.getListaDeEstudantes(), apiLivro.devolverListaLivros());

    private ViewEstudante viewEstudante = new ViewEstudante(controllerEstudante);
    private ViewMatricula viewMatricula = new ViewMatricula(controllerMatricula);
    private ViewBiblioteca viewBiblioteca = new ViewBiblioteca(controllerBiblioteca);

    public void iniciar() {
        // Aqui você pode chamar os métodos que deseja executar ao iniciar a aplicação
        viewEstudante.iniciarProcuraCurso("História");
        // Outras inicializações podem ser feitas aqui
    }

    public void executarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                viewEstudante.iniciarProcuraCurso("História");
                break;
            case 2:
                viewEstudante.iniciarProcuraId();
                break;
            case 3:
                viewMatricula.matricular();
                break;
            case 4:
                viewMatricula.listarDisciplinas();
                break;
            case 5:
                viewMatricula.removerDisciplina();
                break;
            case 6:
                viewBiblioteca.reservarLivro();
                break;
            case 7:
                viewBiblioteca.listarLivros();
                break;
            case 8:
                viewBiblioteca.cancelarReserva(); // Chamar método para cancelar reserva
                break;
            case 0:
                System.out.println("Até mais!");
                break;
            default:
                System.out.println("Opção inválida");
        }
    }
}