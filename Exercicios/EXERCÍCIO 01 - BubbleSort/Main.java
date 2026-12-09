public class Main {

    public static void main(String[] args) {

        EntradaDados entrada = new EntradaDados();
        Exibidor exibidor = new Exibidor();
        Ordenacao ordenador = new BubbleSort();

        int[] vetor = entrada.lerVetor();

        System.out.println("\nVetor original:");
        exibidor.mostrarVetor(vetor);

        ordenador.ordenar(vetor);

        System.out.println("\nVetor ordenado:");
        exibidor.mostrarVetor(vetor);
    }
}