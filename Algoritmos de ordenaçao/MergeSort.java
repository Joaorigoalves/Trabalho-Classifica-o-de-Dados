public static void mergeSort(int[] v, int inicio, int fim) {
    if (inicio < fim) {
        int meio = (inicio + fim) / 2;

        mergeSort(v, inicio, meio);
        mergeSort(v, meio + 1, fim);

        merge(v, inicio, meio, fim);
    }
}

public static void merge(int[] v, int inicio, int meio, int fim) {
    int[] aux = new int[fim - inicio + 1];

    int i = inicio;
    int j = meio + 1;
    int k = 0;

    while (i <= meio && j <= fim) {
        if (v[i] < v[j]) {
            aux[k++] = v[i++];
        } else {
            aux[k++] = v[j++];
        }
    }

    while (i <= meio) {
        aux[k++] = v[i++];
    }

    while (j <= fim) {
        aux[k++] = v[j++];
    }

    for (i = 0; i < aux.length; i++) {
        v[inicio + i] = aux[i];
    }
}