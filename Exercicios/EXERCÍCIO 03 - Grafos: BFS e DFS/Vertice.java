import java.util.ArrayList;
import java.util.List;

public class Vertice {

    private int id;
    private List<Aresta> arestas;

    public Vertice(int id) {
        this.id = id;
        this.arestas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public List<Aresta> getArestas() {
        return arestas;
    }

    public void adicionarAresta(Aresta aresta) {
        arestas.add(aresta);
    }
}