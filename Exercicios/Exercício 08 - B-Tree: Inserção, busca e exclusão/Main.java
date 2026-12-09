public class Main {

    public static void main(String[] args) {

        ArvoreB arvore = new ArvoreB();
        EntradaDados entrada = new EntradaDados();

        int opcao;

        do {
            System.out.println("\n--- ARVORE B ---");
            System.out.println("1 - Inserir valor");
            System.out.println("2 - Buscar valor");
            System.out.println("3 - Excluir valor");
            System.out.println("4 - Mostrar valores");
            System.out.println("0 - Sair");

            opcao = entrada.lerOpcao();

            if (opcao == 1) {

                int valor = entrada.lerNumero();
                arvore.inserir(valor);

            } else if (opcao == 2) {

                int valor = entrada.lerNumero();

                System.out.println(
                        arvore.buscar(valor)
                                ? "Valor encontrado!"
                                : "Valor não encontrado!"
                );

            } else if (opcao == 3) {

                int valor = entrada.lerNumero();
                arvore.excluir(valor);

            } else if (opcao == 4) {

                System.out.println("Valores da árvore:");
                arvore.imprimir();
            }

        } while (opcao != 0);
    }
}