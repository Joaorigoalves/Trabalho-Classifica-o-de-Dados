public class Estado {

    private Vertice vertice;
    private int distancia;

    public Estado(Vertice vertice, int distancia) {
        this.vertice = vertice;
        this.distancia = distancia;
    }

    public Vertice getVertice() {
        return vertice;
    }

    public int getDistancia() {
        return distancia;
    }
}