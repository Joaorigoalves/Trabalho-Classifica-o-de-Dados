import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Grafo grafo = new Grafo();

        for (int i = 0; i < 6; i++) {
            grafo.adicionarVertice(i);
        }

        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(0, 2);
        grafo.adicionarAresta(1, 3);
        grafo.adicionarAresta(1, 4);
        grafo.adicionarAresta(2, 5);

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Exibir grafo");
            System.out.println("2 - Busca em largura (BFS)");
            System.out.println("3 - Busca em profundidade (DFS)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = entrada.nextInt();

            if (opcao >= 2 && opcao <= 3) {

                System.out.print("Vertice inicial: ");

                int inicio = entrada.nextInt();

                if (grafo.buscarVertice(inicio) == null) {
                    System.out.println("Vertice invalido!");
                    continue;
                }

                if (opcao == 2) {

                    BuscaLargura bfs = new BuscaLargura();

                    ResultadoBusca resultado = bfs.executar(grafo, inicio);

                    System.out.println("Resultado BFS:");
                    resultado.exibir();

                } else {

                    BuscaProfundidade dfs = new BuscaProfundidade();

                    ResultadoBusca resultado = dfs.executar(grafo, inicio);

                    System.out.println("Resultado DFS:");
                    resultado.exibir();
                }

            } else if (opcao == 1) {

                grafo.exibirGrafo();

            } else if (opcao != 0) {

                System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        entrada.close();
    }
}