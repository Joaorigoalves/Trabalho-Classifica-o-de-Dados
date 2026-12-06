import java.util.ArrayList;
import java.util.List;

/** Trie que armazena e consulta palavras em inglês sem diferenciar maiúsculas. */
public class Trie {
    private final TrieNode root = new TrieNode();
    private int size;

    /** Insere uma palavra; retorna false se ela não contém somente letras. */
    public boolean insert(String word) {
        String normalized = normalize(word);
        if (normalized == null) return false;

        TrieNode current = root;
        for (char letter : normalized.toCharArray()) {
            current = current.getChildren().computeIfAbsent(letter, key -> new TrieNode());
        }
        if (!current.isEndOfWord()) {
            current.setEndOfWord(true);
            size++;
        }
        return true;
    }

    public boolean contains(String word) {
        String normalized = normalize(word);
        if (normalized == null) return false;
        TrieNode node = findNode(normalized);
        return node != null && node.isEndOfWord();
    }

    /** Retorna até limit palavras que começam com prefix. */
    public List<String> wordsWithPrefix(String prefix, int limit) {
        String normalized = normalize(prefix);
        List<String> result = new ArrayList<>();
        if (normalized == null || limit <= 0) return result;

        TrieNode node = findNode(normalized);
        if (node != null) collect(node, new StringBuilder(normalized), result, limit);
        return result;
    }

    public int size() {
        return size;
    }

    private TrieNode findNode(String text) {
        TrieNode current = root;
        for (char letter : text.toCharArray()) {
            current = current.getChildren().get(letter);
            if (current == null) return null;
        }
        return current;
    }

    private void collect(TrieNode node, StringBuilder word, List<String> result, int limit) {
        if (result.size() >= limit) return;
        if (node.isEndOfWord()) result.add(word.toString());
        for (var entry : node.getChildren().entrySet()) {
            if (result.size() >= limit) break;
            word.append(entry.getKey());
            collect(entry.getValue(), word, result, limit);
            word.deleteCharAt(word.length() - 1);
        }
    }

    private String normalize(String word) {
        if (word == null || word.isBlank()) return null;
        String normalized = word.trim().toLowerCase(java.util.Locale.ROOT);
        return normalized.matches("[a-z]+") ? normalized : null;
    }
}
