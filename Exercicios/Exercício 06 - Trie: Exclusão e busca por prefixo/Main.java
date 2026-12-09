public class Main {

    public static void main(String[] args) {

        Trie trie = new Trie();
        EntradaDados entrada = new EntradaDados();

        int opcao;

        do {
            System.out.println("\n--- TRIE ---");
            System.out.println("1 - Inserir palavra");
            System.out.println("2 - Buscar palavra");
            System.out.println("3 - Excluir palavra");
            System.out.println("4 - Buscar prefixo");
            System.out.println("0 - Sair");

            opcao = entrada.lerOpcao();

            if (opcao == 1) {

                String palavra = entrada.lerPalavra();
                trie.inserir(palavra);

                System.out.println("Palavra inserida!");

            } else if (opcao == 2) {

                String palavra = entrada.lerPalavra();

                System.out.println(
                        trie.buscar(palavra)
                                ? "Palavra encontrada!"
                                : "Palavra não encontrada!"
                );

            } else if (opcao == 3) {

                String palavra = entrada.lerPalavra();

                trie.excluir(palavra);

                System.out.println("Operação de exclusão realizada!");

            } else if (opcao == 4) {

                String prefixo = entrada.lerPalavra();

                System.out.println(
                        trie.buscarPrefixo(prefixo)
                                ? "Prefixo encontrado!"
                                : "Prefixo não encontrado!"
                );
            }

        } while (opcao != 0);
    }
}