import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Dijkstra {

    public ResultadoCaminho executar(Grafo grafo, int inicio) {

        int tamanho = grafo.getVertices().size();

        int[] distancias = new int[tamanho];
        int[] anteriores = new int[tamanho];

        Arrays.fill(distancias, Integer.MAX_VALUE);
        Arrays.fill(anteriores, -1);

        PriorityQueue<Estado> fila = new PriorityQueue<>(
                Comparator.comparingInt(Estado::getDistancia)
        );

        distancias[inicio] = 0;

        fila.add(new Estado(grafo.buscarVertice(inicio), 0));

        while (!fila.isEmpty()) {

            Estado estado = fila.poll();

            Vertice atual = estado.getVertice();
            int distanciaAtual = estado.getDistancia();

            int idAtual = atual.getId();

            if (distanciaAtual > distancias[idAtual]) {
                continue;
            }

            for (Aresta aresta : atual.getArestas()) {

                int idDestino = aresta.getDestino().getId();

                int novaDistancia = distanciaAtual + aresta.getPeso();

                if (novaDistancia < distancias[idDestino]) {

                    distancias[idDestino] = novaDistancia;
                    anteriores[idDestino] = idAtual;

                    fila.add(
                            new Estado(aresta.getDestino(), novaDistancia)
                    );
                }
            }
        }

        return new ResultadoCaminho(distancias, anteriores);
    }
}