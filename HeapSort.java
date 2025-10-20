public class HeapSort {
    public static void main(String args[]) {
        int[] array = { 8, 2, 5, 3, 4, 7, 6, 1, 9 };

        heapSort(array);

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i] + " ");
        }
    }

    private static void heapSort(int[] array) {
        int tamanho = array.length;

        for (int i = tamanho / 2 - 1; i >= 0; i--) {
            heapfy(array, tamanho, i);
        }

        for (int i = tamanho - 1; i > 0; i--) {
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;

            heapfy(array, i, 0);
        }
    }

    private static void heapfy(int[] array, int i, int j) {
        int maior = j;
        int esquerda = 2 * j + 1;
        int direita = 2 * j + 2;

        if (esquerda < i && array[esquerda] > array[maior])
            maior = esquerda;

        if (direita < i && array[direita] > array[maior])
            maior = direita;

        if (maior != j) {
            int temp = array[j];
            array[j] = array[maior];
            array[maior] = temp;

            heapfy(array, i, maior);
        }
    }

}