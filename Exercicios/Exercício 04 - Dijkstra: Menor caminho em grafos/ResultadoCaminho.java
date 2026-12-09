import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResultadoCaminho {

    private int[] distancias;
    private int[] anteriores;

    public ResultadoCaminho(int[] distancias, int[] anteriores) {
        this.distancias = distancias;
        this.anteriores = anteriores;
    }

    public void mostrarDistancias() {

        System.out.println("\nMenores distâncias:");

        for (int i = 0; i < distancias.length; i++) {

            if (distancias[i] == Integer.MAX_VALUE) {
                System.out.println(i + " -> Inalcançável");
            } else {
                System.out.println(i + " -> " + distancias[i]);
            }
        }
    }

    public void mostrarCaminho(int destino) {

        if (destino < 0 || destino >= distancias.length) {
            System.out.println("Destino inválido!");
            return;
        }

        if (distancias[destino] == Integer.MAX_VALUE) {
            System.out.println("Não existe caminho até esse destino!");
            return;
        }

        List<Integer> caminho = new ArrayList<>();

        int atual = destino;

        while (atual != -1) {
            caminho.add(atual);
            atual = anteriores[atual];
        }

        Collections.reverse(caminho);

        System.out.println("Menor caminho: " + caminho);
        System.out.println("Distância total: " + distancias[destino]);
    }
}