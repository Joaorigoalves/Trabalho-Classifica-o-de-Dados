import java.util.Scanner;

public class EntradaDados {

    private Scanner scanner = new Scanner(System.in);

    public int[] lerVetor() {
        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            vetor[i] = scanner.nextInt();
        }

        return vetor;
    }
}