public static void countingSort(int[] v) {
    if (v.length == 0) return;

    int menor = v[0];
    int maior = v[0];

    for (int n : v) {
        if (n < menor) menor = n;
        if (n > maior) maior = n;
    }

    int[] contagem = new int[maior - menor + 1];

    for (int n : v) {
        contagem[n - menor]++;
    }

    int pos = 0;

    for (int i = 0; i < contagem.length; i++) {
        while (contagem[i] > 0) {
            v[pos++] = i + menor;
            contagem[i]--;
        }
    }
}