public static void BFS(Grafo g, int inicio) {
    boolean[] visitado = new boolean[g.vertices];

    Queue<Integer> fila = new LinkedList<>();

    fila.add(inicio);
    visitado[inicio] = true;

    while (!fila.isEmpty()) {
        int atual = fila.poll();

        System.out.print(atual + " ");

        for (Aresta a : g.lista.get(atual)) {
            if (!visitado[a.destino]) {
                visitado[a.destino] = true;
                fila.add(a.destino);
            }
        }
    }
}