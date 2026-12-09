public static void kruskal(Grafo g) {
    List<int[]> arestas = new ArrayList<>();

    for (int i = 0; i < g.vertices; i++) {
        for (Aresta a : g.lista.get(i)) {
            if (i < a.destino) {
                arestas.add(new int[]{i, a.destino, a.peso});
            }
        }
    }

    arestas.sort(Comparator.comparingInt(a -> a[2]));

    int[] pai = new int[g.vertices];

    for (int i = 0; i < g.vertices; i++) {
        pai[i] = i;
    }

    int total = 0;

    for (int[] a : arestas) {
        int raiz1 = encontrar(pai, a[0]);
        int raiz2 = encontrar(pai, a[1]);

        if (raiz1 != raiz2) {
            pai[raiz1] = raiz2;
            total += a[2];
        }
    }

    System.out.println("Peso da AGM: " + total);
}

public static int encontrar(int[] pai, int i) {
    if (pai[i] != i) {
        pai[i] = encontrar(pai, pai[i]);
    }

    return pai[i];
}