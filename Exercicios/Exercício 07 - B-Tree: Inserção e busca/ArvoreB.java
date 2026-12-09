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

        NoB antigaRaiz = raiz;

        if (antigaRaiz.quantidade == 3) {

            NoB novaRaiz = new NoB(false);
            raiz = novaRaiz;
            novaRaiz.filhos[0] = antigaRaiz;

            dividirFilho(novaRaiz, 0);
            inserirNaoCheio(novaRaiz, valor);

        } else {
            inserirNaoCheio(antigaRaiz, valor);
        }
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