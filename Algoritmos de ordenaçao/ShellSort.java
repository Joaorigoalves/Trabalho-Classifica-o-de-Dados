public static void shellSort(int[] v) {
    for (int gap = v.length / 2; gap > 0; gap /= 2) {

        for (int i = gap; i < v.length; i++) {
            int temp = v[i];
            int j = i;

            while (j >= gap && v[j - gap] > temp) {
                v[j] = v[j - gap];
                j -= gap;
            }

            v[j] = temp;
        }
    }
}