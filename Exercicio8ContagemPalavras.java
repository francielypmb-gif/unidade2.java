import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Exercicio8ContagemPalavras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma frase:");
        String frase = scanner.nextLine();

        Map<String, Integer> contagem = contarPalavras(frase);

        System.out.println("\nFrequência de palavras:");
        for (Map.Entry<String, Integer> entry : contagem.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        scanner.close();
    }

    public static Map<String, Integer> contarPalavras(String frase) {
        Map<String, Integer> mapa = new HashMap<>();

        // Coloca tudo em minúsculo para contar corretamente
        frase = frase.toLowerCase();

        // Divide por espaços
        String[] palavras = frase.split("\\s+");

        for (String palavra : palavras) {
            // Remove pontuações simples nas extremidades
            palavra = palavra.replaceAll("^[^a-z0-9á-úà-úç]+|[^a-z0-9á-úà-úç]+$", "");

            if (palavra.isEmpty()) continue;

            if (mapa.containsKey(palavra)) {
                mapa.put(palavra, mapa.get(palavra) + 1);
            } else {
                mapa.put(palavra, 1);
            }
        }

        return mapa;
    }
}
