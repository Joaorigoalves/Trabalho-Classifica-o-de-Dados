import java.util.Scanner;

public class EntradaDados {

    private Scanner scanner = new Scanner(System.in);

    public String lerPalavra() {
        System.out.print("Digite uma palavra ou prefixo: ");
        return scanner.nextLine().toLowerCase();
    }

    public int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        return scanner.nextInt();
    }
}
