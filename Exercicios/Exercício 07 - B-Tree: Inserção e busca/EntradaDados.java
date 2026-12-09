import java.util.Scanner;

public class EntradaDados {

    private Scanner scanner = new Scanner(System.in);

    public int lerNumero() {
        System.out.print("Digite um número: ");
        return scanner.nextInt();
    }

    public int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        return scanner.nextInt();
    }
}