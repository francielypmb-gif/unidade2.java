import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio6FilaClinica {
    public static void main(String[] args) {
        Queue<String> filaPacientes = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Sistema de Fila da Clínica ---");
            System.out.println("1 - Adicionar paciente");
            System.out.println("2 - Atender próximo paciente");
            System.out.println("3 - Exibir fila de espera");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Nome do paciente: ");
                    String nome = scanner.nextLine();
                    filaPacientes.add(nome);
                    System.out.println("Paciente adicionado à fila.");
                    break;
                case 2:
                    if (filaPacientes.isEmpty()) {
                        System.out.println("Nenhum paciente na fila.");
                    } else {
                        String atendido = filaPacientes.poll();
                        System.out.println("Atendendo: " + atendido);
                    }
                    break;
                case 3:
                    System.out.println("Fila de espera: " + filaPacientes);
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
