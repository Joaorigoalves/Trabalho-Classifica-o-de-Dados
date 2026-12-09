import java.util.*;

public class Grafo {
    int vertices;
    List<List<Aresta>> lista;

    public Grafo(int vertices) {
        this.vertices = vertices;
        lista = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            lista.add(new ArrayList<>());
        }
    }

    public void adicionarAresta(int origem, int destino, int peso) {
        lista.get(origem).add(new Aresta(destino, peso));
    }

    public void adicionarArestaNaoDirecionada(int origem, int destino, int peso) {
        lista.get(origem).add(new Aresta(destino, peso));
        lista.get(destino).add(new Aresta(origem, peso));
    }
}