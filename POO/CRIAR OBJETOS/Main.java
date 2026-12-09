public class Main {
    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Rex");
        Gato gato = new Gato("Mimi");

        System.out.println(cachorro.nome);
        cachorro.latir();

        System.out.println(gato.nome);
        gato.miar();
    }
}