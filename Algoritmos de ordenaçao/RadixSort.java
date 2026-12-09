public static void radixSort(int[] v) {
    int maior = v[0];

    for (int n : v) {
        if (n > maior) {
            maior = n;
        }
    }

    for (int exp = 1; maior / exp > 0; exp *= 10) {
        int[] saida = new int[v.length];
        int[] contagem = new int[10];

        for (int n : v) {
            contagem[(n / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            contagem[i] += contagem[i - 1];
        }

        for (int i = v.length - 1; i >= 0; i--) {
            int digito = (v[i] / exp) % 10;
            saida[--contagem[digito]] = v[i];
        }

        for (int i = 0; i < v.length; i++) {
            v[i] = saida[i];
        }
    }
}