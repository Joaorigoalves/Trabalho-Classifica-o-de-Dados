public class BuscaProfundidade {

    private boolean[] visitado;
    private ResultadoBusca resultado;

    public ResultadoBusca executar(Grafo grafo, int inicio) {

        visitado = new boolean[grafo.getVertices().size()];

        resultado = new ResultadoBusca();

        Vertice inicial = grafo.buscarVertice(inicio);

        if (inicial != null) {
            visitar(inicial);
        }

        return resultado;
    }

    private void visitar(Vertice atual) {

        int id = atual.getId();

        visitado[id] = true;

        resultado.adicionar(id);

        for (Aresta a : atual.getArestas()) {

            Vertice vizinho = a.getDestino();

            if (!visitado[vizinho.getId()]) {
                visitar(vizinho);
            }
        }
    }
}
