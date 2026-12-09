public static void bellmanFord(Grafo g, int inicio) {
    int[] dist = new int[g.vertices];

    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[inicio] = 0;

    for (int i = 0; i < g.vertices - 1; i++) {
        for (int u = 0; u < g.vertices; u++) {
            for (Aresta a : g.lista.get(u)) {

                if (dist[u] != Integer.MAX_VALUE &&
                        dist[u] + a.peso < dist[a.destino]) {

                    dist[a.destino] = dist[u] + a.peso;
                }
            }
        }
    }

    for (int u = 0; u < g.vertices; u++) {
        for (Aresta a : g.lista.get(u)) {
            if (dist[u] != Integer.MAX_VALUE &&
                    dist[u] + a.peso < dist[a.destino]) {

                System.out.println("Existe ciclo negativo!");
                return;
            }
        }
    }

    System.out.println(Arrays.toString(dist));
}