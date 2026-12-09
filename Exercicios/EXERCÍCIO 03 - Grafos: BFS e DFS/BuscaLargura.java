import java.util.*;

public class BuscaLargura {

    public ResultadoBusca executar(Grafo grafo, int inicio) {

        ResultadoBusca resultado = new ResultadoBusca();

        boolean[] visitado = new boolean[grafo.getVertices().size()];

        Queue<Vertice> fila = new LinkedList<>();

        Vertice inicial = grafo.buscarVertice(inicio);

        if (inicial == null) {
            return resultado;
        }

        fila.add(inicial);

        visitado[inicio] = true;

        while (!fila.isEmpty()) {

            Vertice atual = fila.poll();

            resultado.adicionar(atual.getId());

            for (Aresta a : atual.getArestas()) {

                int id = a.getDestino().getId();

                if (!visitado[id]) {

                    visitado[id] = true;

                    fila.add(a.getDestino());
                }
            }
        }

        return resultado;
    }
}