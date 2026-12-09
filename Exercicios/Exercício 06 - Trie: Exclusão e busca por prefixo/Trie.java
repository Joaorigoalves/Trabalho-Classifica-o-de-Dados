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

        NoTrie atual = buscarNo(palavra);

        return atual != null && atual.fimDaPalavra;
    }

    public boolean buscarPrefixo(String prefixo) {

        return buscarNo(prefixo) != null;
    }

    private NoTrie buscarNo(String palavra) {

        NoTrie atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {

            char letra = Character.toLowerCase(palavra.charAt(i));
            int indice = letra - 'a';

            if (atual.filhos[indice] == null) {
                return null;
            }

            atual = atual.filhos[indice];
        }

        return atual;
    }

    public void excluir(String palavra) {
        excluir(raiz, palavra.toLowerCase(), 0);
    }

    private boolean excluir(NoTrie atual, String palavra, int nivel) {

        if (atual == null) {
            return false;
        }

        if (nivel == palavra.length()) {

            if (!atual.fimDaPalavra) {
                return false;
            }

            atual.fimDaPalavra = false;

            return semFilhos(atual);
        }

        int indice = palavra.charAt(nivel) - 'a';

        boolean podeExcluir = excluir(
                atual.filhos[indice],
                palavra,
                nivel + 1
        );

        if (podeExcluir) {
            atual.filhos[indice] = null;
        }

        return !atual.fimDaPalavra && semFilhos(atual);
    }

    private boolean semFilhos(NoTrie no) {

        for (NoTrie filho : no.filhos) {

            if (filho != null) {
                return false;
            }
        }

        return true;
    }
}
