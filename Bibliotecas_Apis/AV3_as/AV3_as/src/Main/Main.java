package Main;

import Controller.ControllerMain;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControllerMain controllerMain = new ControllerMain();
        controllerMain.iniciar(); // Chama o método para iniciar

        int opcao;
        do {
            System.out.println("Menu de opções:");
            System.out.println("1 - Listar todos os estudantes do curso de \"História\" na modalidade presencial.");
            System.out.println("2 - Ver detalhes de um estudante específico (pesquisa por ID ou Nome).");
            System.out.println("3 - Permitir que um estudante com status ativo na modalidade presencial se matricule em uma disciplina de acordo com a oferta do curso de \"História\".");
            System.out.println("4 - Listar todas as disciplinas em que um estudante está devidamente matriculado.");
            System.out.println("5 - Remover uma disciplina da matrícula do aluno.");
            System.out.println("6 - Permitir que um estudante com status ativo possa reservar um livro.");
            System.out.println("7 - Listar todos os livros reservados pelo estudante.");
            System.out.println("8 - Cancelar a reserva de um livro selecionado.");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt(); // Lê a opção do usuário
            controllerMain.executarOpcao(opcao); // Chama o método para executar a opção
        } while (opcao != 0);
    }
}