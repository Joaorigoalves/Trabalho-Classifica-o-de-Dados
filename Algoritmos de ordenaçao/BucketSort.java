import java.util.ArrayList;

public static void bucketSort(int[] v) {
    if (v.length == 0) return;

    int menor = v[0];
    int maior = v[0];

    for (int n : v) {
        if (n < menor) menor = n;
        if (n > maior) maior = n;
    }

    int quantidade = (int) Math.sqrt(v.length) + 1;

    ArrayList<Integer>[] baldes = new ArrayList[quantidade];

    for (int i = 0; i < quantidade; i++) {
        baldes[i] = new ArrayList<>();
    }

    for (int n : v) {
        int indice = (int) ((long) (n - (long) menor) * quantidade
                / ((long) maior - menor + 1));

        baldes[indice].add(n);
    }

    int pos = 0;

    for (ArrayList<Integer> balde : baldes) {
        for (int i = 0; i < balde.size(); i++) {
            for (int j = i + 1; j < balde.size(); j++) {
                if (balde.get(i) > balde.get(j)) {
                    int temp = balde.get(i);
                    balde.set(i, balde.get(j));
                    balde.set(j, temp);
                }
            }
        }

        for (int n : balde) {
            v[pos++] = n;
        }
    }
}