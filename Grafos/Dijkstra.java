public static void dijkstra(Grafo g, int inicio) {
    int[] dist = new int[g.vertices];

    Arrays.fill(dist, Integer.MAX_VALUE);

    dist[inicio] = 0;

    PriorityQueue<Integer> fila = new PriorityQueue<>(
            Comparator.comparingInt(v -> dist[v])
    );

    fila.add(inicio);

    while (!fila.isEmpty()) {
        int atual = fila.poll();

        for (Aresta a : g.lista.get(atual)) {
            int novaDist = dist[atual] + a.peso;

            if (novaDist < dist[a.destino]) {
                dist[a.destino] = novaDist;
                fila.add(a.destino);
            }
        }
    }

    System.out.println(Arrays.toString(dist));
}