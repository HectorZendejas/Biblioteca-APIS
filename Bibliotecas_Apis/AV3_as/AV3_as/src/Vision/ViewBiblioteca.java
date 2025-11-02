package Vision;

import Controller.ControllerBiblioteca;
import java.util.Scanner;

public class ViewBiblioteca {

    private ControllerBiblioteca controlador;
    private Scanner captura = new Scanner(System.in);

    public ViewBiblioteca(ControllerBiblioteca controlador) {
        this.controlador = controlador;
    }

    public void listarLivros() {
        System.out.println("Digite o número de ID do estudante".toLowerCase());
        int id = captura.nextInt();
        controlador.listarLivros(id);
    }

    public void reservarLivro() {
        System.out.println("Digite o número de ID do estudante".toLowerCase());
        int id = captura.nextInt();
        captura.nextLine();
        System.out.println("Digite o título do livro que deseja reservar".toLowerCase());
        String titulo = captura.nextLine();
        controlador.reservarLivros(id, titulo);
    }
    public void cancelarReserva() {
        System.out.println("Digite o número de ID do estudante".toLowerCase());
        int id = captura.nextInt();
        captura.nextLine();
        System.out.println("Digite o nome do livro que deseja a retirada".toLowerCase());
        String titulo = captura.nextLine();
        controlador.cancelarReserva(id, titulo);
    }
}
