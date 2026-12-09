import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Carrega somente linhas que consistem em uma palavra inglesa (a-z). */
public class WordListLoader {
    // CambridgeWords coloca algumas classes gramaticais após o verbete,
    // por exemplo "ability (n)" ou "accent(n)".
    private static final Pattern CAMBRIDGE_HEADWORD =
            Pattern.compile("(?i)^([a-z]+)(?:\\s*\\([^)]*\\))?$");

    public int load(Path file, Trie trie) throws IOException {
        int added = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Linhas indentadas são exemplos ou definições, não verbetes.
                if (line.isEmpty() || Character.isWhitespace(line.charAt(0))) continue;
                String candidate = line.trim();
                Matcher matcher = CAMBRIDGE_HEADWORD.matcher(candidate);
                if (matcher.matches() && trie.insert(matcher.group(1))) added++;
            }
        }
        return added;
    }
}
