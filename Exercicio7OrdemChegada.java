import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio7OrdemChegada {
    public static void main(String[] args) {
        Queue<String> filaClientes = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome dos clientes conforme a chegada (FIM para parar):");
        while (true) {
            String nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("FIM")) break;
            filaClientes.add(nome);
        }

        System.out.println("\nOrdem de chegada:");
        System.out.println(filaClientes);

        System.out.println("\nOrdem de saída (atendimento):");
        while (!filaClientes.isEmpty()) {
            String atendido = filaClientes.poll();
            System.out.println("Atendendo: " + atendido);
        }

        scanner.close();
    }
}