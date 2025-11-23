import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Exercicio2RemoverDuplicados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> contatos = new ArrayList<>();

        System.out.println("Digite os nomes dos contatos (digite FIM para parar):");
        while (true) {
            String nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("FIM")) {
                break;
            }
            contatos.add(nome);
        }

        System.out.println("\nLista original (com possíveis duplicados):");
        System.out.println(contatos);

        ArrayList<String> listaSemDuplicados = removerDuplicados(contatos);

        System.out.println("\nLista sem duplicados:");
        System.out.println(listaSemDuplicados);

        scanner.close();
    }

    public static ArrayList<String> removerDuplicados(ArrayList<String> lista) {
        HashSet<String> vistos = new HashSet<>();
        ArrayList<String> resultado = new ArrayList<>();

        for (String nome : lista) {
            if (!vistos.contains(nome)) {
                vistos.add(nome);
                resultado.add(nome);
            }
        }

        return resultado;
    }
}