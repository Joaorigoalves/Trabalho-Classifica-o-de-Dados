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
        for (Vertice v : vertices) {
            if (v.getId() == id) {
                return v;
            }
        }

        return null;
    }

    public void adicionarAresta(int origem, int destino) {

        Vertice v1 = buscarVertice(origem);
        Vertice v2 = buscarVertice(destino);

        if (v1 != null && v2 != null) {
            v1.adicionarAresta(new Aresta(v2));
            v2.adicionarAresta(new Aresta(v1));
        }
    }

    public List<Vertice> getVertices() {
        return vertices;
    }

    public void exibirGrafo() {

        for (Vertice v : vertices) {

            System.out.print(v.getId() + " -> ");

            for (Aresta a : v.getArestas()) {
                System.out.print(a.getDestino().getId() + " ");
            }

            System.out.println();
        }
    }
}