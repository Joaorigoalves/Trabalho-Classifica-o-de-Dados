public class Main {

    public static void main(String[] args) {

        Grafo grafo = new Grafo();

        for (int i = 0; i < 6; i++) {
            grafo.adicionarVertice(i);
        }

        grafo.adicionarArestaNaoDirecionada(0, 1, 4);
        grafo.adicionarArestaNaoDirecionada(0, 2, 2);
        grafo.adicionarArestaNaoDirecionada(1, 2, 1);
        grafo.adicionarArestaNaoDirecionada(1, 3, 5);
        grafo.adicionarArestaNaoDirecionada(2, 3, 8);
        grafo.adicionarArestaNaoDirecionada(2, 4, 10);
        grafo.adicionarArestaNaoDirecionada(3, 4, 2);
        grafo.adicionarArestaNaoDirecionada(3, 5, 6);
        grafo.adicionarArestaNaoDirecionada(4, 5, 3);

        EntradaDados entrada = new EntradaDados();
        Dijkstra dijkstra = new Dijkstra();

        int opcao;

        do {

            System.out.println("\n--- DIJKSTRA ---");
            System.out.println("1 - Mostrar grafo");
            System.out.println("2 - Calcular menores distâncias");
            System.out.println("0 - Sair");

            opcao = entrada.lerNumero("Escolha: ");

            if (opcao == 1) {

                grafo.mostrarGrafo();

            } else if (opcao == 2) {

                int inicio = entrada.lerNumero("Vértice inicial (0 a 5): ");

                if (grafo.buscarVertice(inicio) == null) {
                    System.out.println("Vértice inválido!");
                    continue;
                }

                ResultadoCaminho resultado = dijkstra.executar(grafo, inicio);

                resultado.mostrarDistancias();

                int destino = entrada.lerNumero("Escolha o destino: ");

                resultado.mostrarCaminho(destino);
            }

        } while (opcao != 0);
    }
}