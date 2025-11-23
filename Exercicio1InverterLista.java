import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio1InverterLista {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tarefas = new ArrayList<>();

        System.out.println("Digite suas tarefas do dia (digite FIM para parar):");
        while (true) {
            String tarefa = scanner.nextLine();
            if (tarefa.equalsIgnoreCase("FIM")) {
                break;
            }
            tarefas.add(tarefa);
        }

        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa adicionada.");
            scanner.close();
            return;
        }

        System.out.println("\nComo deseja visualizar a lista?");
        System.out.println("1 - Ordem normal");
        System.out.println("2 - Ordem inversa");
        int opcao = scanner.nextInt();

        if (opcao == 1) {
            System.out.println("\nTarefas na ordem normal:");
            for (String t : tarefas) {
                System.out.println("- " + t);
            }
        } else if (opcao == 2) {
            // Inverte "na unha", sem usar métodos prontos de inversão
            for (int i = 0; i < tarefas.size() / 2; i++) {
                int j = tarefas.size() - 1 - i;
                String temp = tarefas.get(i);
                tarefas.set(i, tarefas.get(j));
                tarefas.set(j, temp);
            }

            System.out.println("\nTarefas na ordem inversa:");
            for (String t : tarefas) {
                System.out.println("- " + t);
            }
        } else {
            System.out.println("Opção inválida.");
        }

        scanner.close();
    }
}