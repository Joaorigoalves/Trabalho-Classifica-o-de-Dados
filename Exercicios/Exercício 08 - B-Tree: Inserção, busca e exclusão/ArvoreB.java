public class ArvoreB {

    private NoB raiz;

    public ArvoreB() {
        raiz = new NoB(true);
    }

    public boolean buscar(int valor) {
        return buscar(raiz, valor);
    }

    private boolean buscar(NoB no, int valor) {

        int i = 0;

        while (i < no.quantidade && valor > no.chaves[i]) {
            i++;
        }

        if (i < no.quantidade && valor == no.chaves[i]) {
            return true;
        }

        if (no.folha) {
            return false;
        }

        return buscar(no.filhos[i], valor);
    }

    public void inserir(int valor) {

        if (buscar(valor)) {
            System.out.println("Valor já existe!");
            return;
        }

        if (raiz.quantidade == 3) {

            NoB novaRaiz = new NoB(false);
            novaRaiz.filhos[0] = raiz;

            dividirFilho(novaRaiz, 0);

            raiz = novaRaiz;
        }

        inserirNaoCheio(raiz, valor);
    }

    private void inserirNaoCheio(NoB no, int valor) {

        int i = no.quantidade - 1;

        if (no.folha) {

            while (i >= 0 && valor < no.chaves[i]) {
                no.chaves[i + 1] = no.chaves[i];
                i--;
            }

            no.chaves[i + 1] = valor;
            no.quantidade++;

        } else {

            while (i >= 0 && valor < no.chaves[i]) {
                i--;
            }

            i++;

            if (no.filhos[i].quantidade == 3) {

                dividirFilho(no, i);

                if (valor > no.chaves[i]) {
                    i++;
                }
            }

            inserirNaoCheio(no.filhos[i], valor);
        }
    }

    private void dividirFilho(NoB pai, int indice) {

        NoB cheio = pai.filhos[indice];
        NoB novo = new NoB(cheio.folha);

        novo.quantidade = 1;
        novo.chaves[0] = cheio.chaves[2];

        if (!cheio.folha) {
            novo.filhos[0] = cheio.filhos[2];
            novo.filhos[1] = cheio.filhos[3];
        }

        cheio.quantidade = 1;

        for (int i = pai.quantidade; i >= indice + 1; i--) {
            pai.filhos[i + 1] = pai.filhos[i];
        }

        pai.filhos[indice + 1] = novo;

        for (int i = pai.quantidade - 1; i >= indice; i--) {
            pai.chaves[i + 1] = pai.chaves[i];
        }

        pai.chaves[indice] = cheio.chaves[1];
        pai.quantidade++;
    }

    public void excluir(int valor) {

        if (!buscar(valor)) {
            System.out.println("Valor não encontrado!");
            return;
        }

        remover(raiz, valor);

        if (raiz.quantidade == 0 && !raiz.folha) {
            raiz = raiz.filhos[0];
        }
    }

    private int encontrarChave(NoB no, int valor) {

        int indice = 0;

        while (indice < no.quantidade && no.chaves[indice] < valor) {
            indice++;
        }

        return indice;
    }

    private void remover(NoB no, int valor) {

        int indice = encontrarChave(no, valor);

        if (indice < no.quantidade && no.chaves[indice] == valor) {

            if (no.folha) {
                removerDaFolha(no, indice);
            } else {
                removerDeNoInterno(no, indice);
            }

        } else {

            if (no.folha) {
                return;
            }

            boolean ultimaPosicao = indice == no.quantidade;

            if (no.filhos[indice].quantidade < 2) {
                preencher(no, indice);
            }

            if (ultimaPosicao && indice > no.quantidade) {
                remover(no.filhos[indice - 1], valor);
            } else {
                remover(no.filhos[indice], valor);
            }
        }
    }

    private void removerDaFolha(NoB no, int indice) {

        for (int i = indice + 1; i < no.quantidade; i++) {
            no.chaves[i - 1] = no.chaves[i];
        }

        no.quantidade--;
    }

    private void removerDeNoInterno(NoB no, int indice) {

        int valor = no.chaves[indice];

        if (no.filhos[indice].quantidade >= 2) {

            int antecessor = obterAntecessor(no, indice);

            no.chaves[indice] = antecessor;

            remover(no.filhos[indice], antecessor);

        } else if (no.filhos[indice + 1].quantidade >= 2) {

            int sucessor = obterSucessor(no, indice);

            no.chaves[indice] = sucessor;

            remover(no.filhos[indice + 1], sucessor);

        } else {

            juntar(no, indice);

            remover(no.filhos[indice], valor);
        }
    }

    private int obterAntecessor(NoB no, int indice) {

        NoB atual = no.filhos[indice];

        while (!atual.folha) {
            atual = atual.filhos[atual.quantidade];
        }

        return atual.chaves[atual.quantidade - 1];
    }

    private int obterSucessor(NoB no, int indice) {

        NoB atual = no.filhos[indice + 1];

        while (!atual.folha) {
            atual = atual.filhos[0];
        }

        return atual.chaves[0];
    }

    private void preencher(NoB no, int indice) {

        if (indice > 0 && no.filhos[indice - 1].quantidade >= 2) {
            emprestarAnterior(no, indice);

        } else if (indice < no.quantidade
                && no.filhos[indice + 1].quantidade >= 2) {
            emprestarProximo(no, indice);

        } else {

            if (indice < no.quantidade) {
                juntar(no, indice);
            } else {
                juntar(no, indice - 1);
            }
        }
    }

    private void emprestarAnterior(NoB no, int indice) {

        NoB filho = no.filhos[indice];
        NoB irmao = no.filhos[indice - 1];

        for (int i = filho.quantidade - 1; i >= 0; i--) {
            filho.chaves[i + 1] = filho.chaves[i];
        }

        if (!filho.folha) {

            for (int i = filho.quantidade; i >= 0; i--) {
                filho.filhos[i + 1] = filho.filhos[i];
            }

            filho.filhos[0] = irmao.filhos[irmao.quantidade];
        }

        filho.chaves[0] = no.chaves[indice - 1];

        no.chaves[indice - 1] =
                irmao.chaves[irmao.quantidade - 1];

        filho.quantidade++;
        irmao.quantidade--;
    }

    private void emprestarProximo(NoB no, int indice) {

        NoB filho = no.filhos[indice];
        NoB irmao = no.filhos[indice + 1];

        filho.chaves[filho.quantidade] = no.chaves[indice];

        if (!filho.folha) {
            filho.filhos[filho.quantidade + 1] = irmao.filhos[0];
        }

        no.chaves[indice] = irmao.chaves[0];

        for (int i = 1; i < irmao.quantidade; i++) {
            irmao.chaves[i - 1] = irmao.chaves[i];
        }

        if (!irmao.folha) {

            for (int i = 1; i <= irmao.quantidade; i++) {
                irmao.filhos[i - 1] = irmao.filhos[i];
            }
        }

        filho.quantidade++;
        irmao.quantidade--;
    }

    private void juntar(NoB no, int indice) {

        NoB filho = no.filhos[indice];
        NoB irmao = no.filhos[indice + 1];

        filho.chaves[1] = no.chaves[indice];

        for (int i = 0; i < irmao.quantidade; i++) {
            filho.chaves[i + 2] = irmao.chaves[i];
        }

        if (!filho.folha) {

            for (int i = 0; i <= irmao.quantidade; i++) {
                filho.filhos[i + 2] = irmao.filhos[i];
            }
        }

        for (int i = indice + 1; i < no.quantidade; i++) {
            no.chaves[i - 1] = no.chaves[i];
        }

        for (int i = indice + 2; i <= no.quantidade; i++) {
            no.filhos[i - 1] = no.filhos[i];
        }

        filho.quantidade += irmao.quantidade + 1;
        no.quantidade--;
    }

    public void imprimir() {
        imprimir(raiz);
        System.out.println();
    }

    private void imprimir(NoB no) {

        int i;

        for (i = 0; i < no.quantidade; i++) {

            if (!no.folha) {
                imprimir(no.filhos[i]);
            }

            System.out.print(no.chaves[i] + " ");
        }

        if (!no.folha) {
            imprimir(no.filhos[i]);
        }
    }
}