public class NoB {

    int[] chaves = new int[3];
    NoB[] filhos = new NoB[4];

    int quantidade;
    boolean folha;

    public NoB(boolean folha) {
        this.folha = folha;
        quantidade = 0;
    }
}
