package br.com.fiap.main;

import br.com.fiap.beans.*;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Usuário");
            System.out.println("3 - Cadastrar Curso");
            System.out.println("4 - Cadastrar Mentor");
            System.out.println("5 - Avaliar Curso");
            System.out.println("6 - Mostrar Progresso");
            System.out.println("7 - Recomendações IA");
            System.out.println("8 - Conquistas");
            System.out.println("9 - Trilhas de Aprendizado");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    cadastrarAluno(scanner);
                    break;
                case 2:
                    cadastrarUsuario(scanner);
                    break;
                case 3:
                    cadastrarCurso(scanner);
                    break;
                case 4:
                    cadastrarMentor(scanner);
                    break;
                case 5:
                    avaliarCurso(scanner);
                    break;
                case 6:
                    mostrarProgresso(scanner);
                    break;
                case 7:
                    recomendarCurso(scanner);
                    break;
                case 8:
                    registrarConquista(scanner);
                    break;
                case 9:
                    cadastrarTrilha(scanner);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // Exemplos de métodos para cada opção
    private static void cadastrarAluno(Scanner scanner) {
        System.out.print("Digite o RM: ");
        int rm = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        Aluno aluno = new Aluno();
        // aqui você precisaria criar construtor ou setters
        System.out.println("Aluno cadastrado: " + nome);
    }

    private static void cadastrarUsuario(Scanner scanner) {
        System.out.print("Digite o ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o email: ");
        String email = scanner.nextLine();

        Usuario usuario = new Usuario();
        System.out.println("Usuário cadastrado: " + nome);
    }

    private static void cadastrarCurso(Scanner scanner) {
        System.out.print("Digite o ID do curso: ");
        int idCurso = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Digite o título: ");
        String titulo = scanner.nextLine();

        Curso curso = new Curso();
        System.out.println("Curso cadastrado: " + titulo);
    }

    private static void cadastrarMentor(Scanner scanner) {
        System.out.print("Digite o nome do mentor: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a especialidade: ");
        String esp = scanner.nextLine();

        Mentor mentor = new Mentor();
        System.out.println("Mentor cadastrado: " + nome);
    }

    private static void avaliarCurso(Scanner scanner) {
        System.out.print("Digite a nota (0-10): ");
        int nota = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Digite o comentário: ");
        String comentario = scanner.nextLine();

        AvaliacaoCurso avaliacao = new AvaliacaoCurso();
        System.out.println("Avaliação registrada: " + nota + " - " + comentario);
    }

    private static void mostrarProgresso(Scanner scanner) {
        System.out.print("Digite o percentual concluído: ");
        double perc = scanner.nextDouble();

        Progresso progresso = new Progresso();
        System.out.println("Progresso atualizado: " + perc + "%");
    }

    private static void recomendarCurso(Scanner scanner) {
        System.out.print("Digite o motivo da recomendação: ");
        String motivo = scanner.nextLine();

        RecomendacaoIa rec = new RecomendacaoIa();
        System.out.println("Recomendação criada: " + motivo);
    }

    private static void registrarConquista(Scanner scanner) {
        System.out.print("Digite o título da conquista: ");
        String titulo = scanner.nextLine();

        Conquista conquista = new Conquista();
        System.out.println("Conquista registrada: " + titulo);
    }

    private static void cadastrarTrilha(Scanner scanner) {
        System.out.print("Digite o nome da trilha: ");
        String nome = scanner.nextLine();

        TrilhaAprendizado trilha = new TrilhaAprendizado();
        System.out.println("Trilha cadastrada: " + nome);
    }

}
