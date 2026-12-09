import java.util.Scanner;

public class EntradaDados {

    private Scanner scanner = new Scanner(System.in);

    public int lerNumero(String mensagem) {

        System.out.print(mensagem);

        return Integer.parseInt(scanner.nextLine());
    }
}