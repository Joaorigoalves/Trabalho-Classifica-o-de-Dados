import java.util.ArrayList;
import java.util.List;

public class ResultadoBusca {

    private List<Integer> ordem;

    public ResultadoBusca() {
        ordem = new ArrayList<>();
    }

    public void adicionar(int vertice) {
        ordem.add(vertice);
    }

    public void exibir() {
        System.out.println(ordem);
    }

    public List<Integer> getOrdem() {
        return ordem;
    }
}