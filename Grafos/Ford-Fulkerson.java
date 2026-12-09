public static int fordFulkerson(int[][] capacidade, int origem, int destino) {
    int n = capacidade.length;

    int[][] residual = new int[n][n];

    for (int i = 0; i < n; i++) {
        residual[i] = capacidade[i].clone();
    }

    int fluxoMaximo = 0;

    while (true) {
        int[] pai = new int[n];

        Arrays.fill(pai, -1);

        Queue<Integer> fila = new LinkedList<>();

        fila.add(origem);
        pai[origem] = origem;

        while (!fila.isEmpty()) {
            int atual = fila.poll();

            for (int i = 0; i < n; i++) {
                if (pai[i] == -1 && residual[atual][i] > 0) {
                    pai[i] = atual;
                    fila.add(i);
                }
            }
        }

        if (pai[destino] == -1) {
            break;
        }

        int gargalo = Integer.MAX_VALUE;

        for (int v = destino; v != origem; v = pai[v]) {
            gargalo = Math.min(gargalo, residual[pai[v]][v]);
        }

        for (int v = destino; v != origem; v = pai[v]) {
            int u = pai[v];

            residual[u][v] -= gargalo;
            residual[v][u] += gargalo;
        }

        fluxoMaximo += gargalo;
    }

    return fluxoMaximo;
}