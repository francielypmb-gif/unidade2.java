import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio3MesclarListas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> lista1 = new ArrayList<>();
        ArrayList<String> lista2 = new ArrayList<>();

        System.out.println("Digite os convidados da LISTA 1 (digite FIM para parar):");
        while (true) {
            String nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("FIM")) break;
            lista1.add(nome);
        }

        System.out.println("Digite os convidados da LISTA 2 (digite FIM para parar):");
        while (true) {
            String nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("FIM")) break;
            lista2.add(nome);
        }

        ArrayList<String> listaMesclada = mesclarListas(lista1, lista2);

        System.out.println("\nLista mesclada (intercalada):");
        System.out.println(listaMesclada);

        scanner.close();
    }

    public static ArrayList<String> mesclarListas(ArrayList<String> l1, ArrayList<String> l2) {
        ArrayList<String> resultado = new ArrayList<>();

        int tamanhoMax = Math.max(l1.size(), l2.size());

        for (int i = 0; i < tamanhoMax; i++) {
            if (i < l1.size()) {
                resultado.add(l1.get(i));
            }
            if (i < l2.size()) {
                resultado.add(l2.get(i));
            }
        }

        return resultado;
    }
}
