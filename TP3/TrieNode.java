import java.util.TreeMap;

/** Nó de uma Trie para palavras inglesas compostas por letras de a a z. */
public class TrieNode {
    private final TreeMap<Character, TrieNode> children = new TreeMap<>();
    private boolean endOfWord;

    public TreeMap<Character, TrieNode> getChildren() {
        return children;
    }

    public boolean isEndOfWord() {
        return endOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        this.endOfWord = endOfWord;
    }
}
