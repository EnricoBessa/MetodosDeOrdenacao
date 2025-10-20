public class QuickSort {
    public static void main(String args[]) {
        int[] array = { 8, 2, 5, 3, 4, 7, 6, 1 , 9};

        quickSort(array, 0, array.length - 1);

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i] + " ");
        }
    }

    private static void quickSort(int[] array, int inicio, int fim) {
        if (fim <= inicio)
            return;

        int pivot = partition(array, inicio, fim);

        quickSort(array, inicio, pivot - 1);
        quickSort(array, pivot + 1, fim);

    }

    private static int partition(int[] array, int inicio, int fim) {
        int pivot = array[fim];
        int i = inicio - 1;

        for (int j = inicio; j <= fim - 1; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        i++;
        int temp = array[i];
        array[i] = array[fim];
        array[fim] = temp;

        return i;
    }
}