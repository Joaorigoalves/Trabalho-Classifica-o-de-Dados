import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/** Aplicação de terminal para verificar palavras usando uma Trie. */
public class Main {
    private static final int SUGGESTION_LIMIT = 10;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }

    private static void run(Scanner scanner) {
        WordListLoader loader = new WordListLoader();
        while (true) {
            System.out.println("\n=== Verificador de palavras em inglês (Trie) ===");
            System.out.println("1 - Usar CambridgeWords.txt");
            System.out.println("2 - Usar words.txt");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            String option = scanner.nextLine().trim();

            if (option.equals("0")) return;
            if (!option.equals("1") && !option.equals("2")) {
                System.out.println("Opção inválida.");
                continue;
            }

            System.out.print("Caminho do arquivo [Enter para usar o padrão]: ");
            String enteredPath = scanner.nextLine().trim();
            Path file = enteredPath.isEmpty()
                    ? Path.of(option.equals("1") ? "CambridgeWords.txt" : "words.txt")
                    : Path.of(enteredPath);

            Trie trie = new Trie();
            try {
                loader.load(file, trie);
            } catch (IOException exception) {
                System.out.println("Não foi possível ler o arquivo: " + file.toAbsolutePath());
                System.out.println("Confira o caminho e tente novamente.");
                continue;
            }
            System.out.println("Dicionário carregado: " + trie.size() + " palavras únicas.");
            checkWords(scanner, trie);
        }
    }

    private static void checkWords(Scanner scanner, Trie trie) {
        while (true) {
            System.out.print("Digite uma palavra (ou :menu para trocar a lista): ");
            String word = scanner.nextLine().trim();
            if (word.equalsIgnoreCase(":menu")) return;
            if (!word.matches("(?i)[a-z]+")) {
                System.out.println("Digite apenas uma palavra usando letras de A a Z.");
                continue;
            }

            if (trie.contains(word)) {
                System.out.println("'" + word + "' está na lista escolhida.");
            } else {
                System.out.println("'" + word + "' não está na lista escolhida.");
                List<String> suggestions = trie.wordsWithPrefix(word, SUGGESTION_LIMIT);
                if (!suggestions.isEmpty()) {
                    System.out.println("Palavras que começam assim: " + String.join(", ", suggestions));
                }
            }
        }
    }
}
