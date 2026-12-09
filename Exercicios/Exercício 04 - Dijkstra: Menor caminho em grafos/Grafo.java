import java.util.ArrayList;
import java.util.List;

public class Grafo {

    private List<Vertice> vertices;

    public Grafo() {
        vertices = new ArrayList<>();
    }

    public void adicionarVertice(int id) {
        vertices.add(new Vertice(id));
    }

    public Vertice buscarVertice(int id) {

        for (Vertice vertice : vertices) {

            if (vertice.getId() == id) {
                return vertice;
            }
        }

        return null;
    }

    public void adicionarAresta(int origem, int destino, int peso) {

        if (peso < 0) {
            throw new IllegalArgumentException("Dijkstra não aceita pesos negativos.");
        }

        Vertice v1 = buscarVertice(origem);
        Vertice v2 = buscarVertice(destino);

        if (v1 == null || v2 == null) {
            throw new IllegalArgumentException("Vértice não encontrado.");
        }

        v1.adicionarAresta(new Aresta(v2, peso));
    }

    public void adicionarArestaNaoDirecionada(int origem, int destino, int peso) {

        adicionarAresta(origem, destino, peso);
        adicionarAresta(destino, origem, peso);
    }

    public List<Vertice> getVertices() {
        return vertices;
    }

    public void mostrarGrafo() {

        for (Vertice vertice : vertices) {

            System.out.print(vertice.getId() + " -> ");

            for (Aresta aresta : vertice.getArestas()) {

                System.out.print(
                        aresta.getDestino().getId()
                                + "(" + aresta.getPeso() + ") "
                );
            }

            System.out.println();
        }
    }
}