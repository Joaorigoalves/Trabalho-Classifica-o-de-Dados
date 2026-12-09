public class Main {

    public static void main(String[] args) {

        Trie trie = new Trie();
        EntradaDados entrada = new EntradaDados();

        int opcao;

        do {
            System.out.println("\n--- TRIE ---");
            System.out.println("1 - Inserir palavra");
            System.out.println("2 - Buscar palavra");
            System.out.println("0 - Sair");

            opcao = entrada.lerOpcao();

            if (opcao == 1) {

                String palavra = entrada.lerPalavra();
                trie.inserir(palavra);

                System.out.println("Palavra inserida!");

            } else if (opcao == 2) {

                String palavra = entrada.lerPalavra();

                if (trie.buscar(palavra)) {
                    System.out.println("Palavra encontrada!");
                } else {
                    System.out.println("Palavra não encontrada!");
                }
            }

        } while (opcao != 0);
    }
}