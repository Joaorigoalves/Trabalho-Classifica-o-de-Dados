public class ArvoreB {
    NoB raiz = new NoB();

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
        if (raiz.quantidade == 3) {
            NoB novaRaiz = new NoB();
            novaRaiz.folha = false;
            novaRaiz.filhos[0] = raiz;

            dividir(novaRaiz, 0);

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
                dividir(no, i);

                if (valor > no.chaves[i]) {
                    i++;
                }
            }

            inserirNaoCheio(no.filhos[i], valor);
        }
    }

    private void dividir(NoB pai, int indice) {
        NoB cheio = pai.filhos[indice];
        NoB novo = new NoB();

        novo.folha = cheio.folha;
        novo.quantidade = 1;

        novo.chaves[0] = cheio.chaves[2];

        if (!cheio.folha) {
            novo.filhos[0] = cheio.filhos[2];
            novo.filhos[1] = cheio.filhos[3];
        }

        int meio = cheio.chaves[1];

        cheio.quantidade = 1;

        for (int j = pai.quantidade; j > indice; j--) {
            pai.filhos[j + 1] = pai.filhos[j];
        }

        pai.filhos[indice + 1] = novo;

        for (int j = pai.quantidade - 1; j >= indice; j--) {
            pai.chaves[j + 1] = pai.chaves[j];
        }

        pai.chaves[indice] = meio;
        pai.quantidade++;
    }
}