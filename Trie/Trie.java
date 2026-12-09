public class Trie {
    NoTrie raiz = new NoTrie();

    public void inserir(String palavra) {
        NoTrie atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {
            int indice = palavra.charAt(i) - 'a';

            if (atual.filhos[indice] == null) {
                atual.filhos[indice] = new NoTrie();
            }

            atual = atual.filhos[indice];
        }

        atual.fimPalavra = true;
    }

    public boolean buscar(String palavra) {
        NoTrie atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {
            int indice = palavra.charAt(i) - 'a';

            if (atual.filhos[indice] == null) {
                return false;
            }

            atual = atual.filhos[indice];
        }

        return atual.fimPalavra;
    }

    public boolean buscarPrefixo(String prefixo) {
        NoTrie atual = raiz;

        for (int i = 0; i < prefixo.length(); i++) {
            int indice = prefixo.charAt(i) - 'a';

            if (atual.filhos[indice] == null) {
                return false;
            }

            atual = atual.filhos[indice];
        }

        return true;
    }
}