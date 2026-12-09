public static void prim(Grafo g) {
    boolean[] visitado = new boolean[g.vertices];

    int[] dist = new int[g.vertices];

    Arrays.fill(dist, Integer.MAX_VALUE);

    dist[0] = 0;

    int total = 0;

    for (int i = 0; i < g.vertices; i++) {
        int menor = -1;

        for (int j = 0; j < g.vertices; j++) {
            if (!visitado[j] &&
                    (menor == -1 || dist[j] < dist[menor])) {
                menor = j;
            }
        }

        if (menor == -1 || dist[menor] == Integer.MAX_VALUE) {
            System.out.println("Grafo desconexo!");
            return;
        }

        visitado[menor] = true;
        total += dist[menor];

        for (Aresta a : g.lista.get(menor)) {
            if (!visitado[a.destino] && a.peso < dist[a.destino]) {
                dist[a.destino] = a.peso;
            }
        }
    }

    System.out.println("Peso da AGM: " + total);
}