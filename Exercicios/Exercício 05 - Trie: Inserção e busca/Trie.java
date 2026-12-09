public class Trie {

    private NoTrie raiz;

    public Trie() {
        raiz = new NoTrie();
    }

    public void inserir(String palavra) {

        NoTrie atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {

            char letra = Character.toLowerCase(palavra.charAt(i));
            int indice = letra - 'a';

            if (atual.filhos[indice] == null) {
                atual.filhos[indice] = new NoTrie();
            }

            atual = atual.filhos[indice];
        }

        atual.fimDaPalavra = true;
    }

    public boolean buscar(String palavra) {

        NoTrie atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {

            char letra = Character.toLowerCase(palavra.charAt(i));
            int indice = letra - 'a';

            if (atual.filhos[indice] == null) {
                return false;
            }

            atual = atual.filhos[indice];
        }

        return atual.fimDaPalavra;
    }
}