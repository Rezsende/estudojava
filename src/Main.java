import java.util.Scanner;
import service.PessoaService;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CADASTRO COM POSTGRESQL ===");
        Scanner scanner = new Scanner(System.in);
        PessoaService pessoaService = new PessoaService();
        int opcao;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Adicionar pessoa");
            System.out.println("2. Listar pessoas");
            System.out.println("3. Buscar pessoa");
            System.out.println("4. Excluir pessoa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Sobre Nome: ");
                    String sobreNome = scanner.nextLine();

                    pessoaService.adicionarPessoa(nome, idade, sobreNome);
                    break;
                case 2:
                    pessoaService.listarPessoas();
                    break;
                case 3:
                    System.out.print("Nome para buscar: ");
                    String busca = scanner.nextLine();
                    pessoaService.buscarPessoa(busca);
                    break;
                case 4:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    pessoaService.excluirPessoa(id);
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);

        scanner.close();
    }
}