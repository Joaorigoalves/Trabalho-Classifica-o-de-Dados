public static void kahn(Grafo g) {
    int[] grau = new int[g.vertices];

    for (int i = 0; i < g.vertices; i++) {
        for (Aresta a : g.lista.get(i)) {
            grau[a.destino]++;
        }
    }

    Queue<Integer> fila = new LinkedList<>();

    for (int i = 0; i < g.vertices; i++) {
        if (grau[i] == 0) {
            fila.add(i);
        }
    }

    int contador = 0;

    while (!fila.isEmpty()) {
        int atual = fila.poll();

        System.out.print(atual + " ");
        contador++;

        for (Aresta a : g.lista.get(atual)) {
            grau[a.destino]--;

            if (grau[a.destino] == 0) {
                fila.add(a.destino);
            }
        }
    }

    if (contador != g.vertices) {
        System.out.println("\nExiste ciclo no grafo!");
    }
}