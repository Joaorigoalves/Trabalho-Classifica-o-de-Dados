public static void DFS(Grafo g, int atual, boolean[] visitado) {
    visitado[atual] = true;

    System.out.print(atual + " ");

    for (Aresta a : g.lista.get(atual)) {
        if (!visitado[a.destino]) {
            DFS(g, a.destino, visitado);
        }
    }
}