public class MergeSort {

    public static void main(String args[]) {
        int[] array = { 8, 2, 5, 3, 4, 7, 6, 1 };

        mergeSort(array);

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i] + " ");
        }
    }

    private static void mergeSort(int[] array) {
        int tamanho = array.length;

        if (tamanho <= 1)
            return;

        int meio = tamanho / 2;
        int[] arrayEsquerda = new int[meio];
        int[] arrayDireita = new int[tamanho - meio];

        int marcador_esquerda = 0;
        int marcador_direita = 0;

        for (; marcador_esquerda < tamanho; marcador_esquerda++) {
            if (marcador_esquerda < meio) {
                arrayEsquerda[marcador_esquerda] = array[marcador_esquerda];
            } else {
                arrayDireita[marcador_direita] = array[marcador_esquerda];
                marcador_direita++;
            }
        }

        mergeSort(arrayEsquerda);
        mergeSort(arrayDireita);
        merge(arrayEsquerda, arrayDireita, array);
    }

    private static void merge(int[] array_esquerda, int[] array_direita, int[] array) {
        int tamanho_esquerda = array.length / 2;
        int tamanho_direita = array.length - tamanho_esquerda;

        int marcador_array = 0;
        int marcador_esquerda = 0;
        int marcador_direita = 0;

        while (marcador_esquerda < tamanho_esquerda && marcador_direita < tamanho_direita) {
            if (array_esquerda[marcador_esquerda] < array_direita[marcador_direita]) {
                array[marcador_array] = array_esquerda[marcador_esquerda];
                marcador_array++;
                marcador_esquerda++;
            } else {
                array[marcador_array] = array_direita[marcador_direita];
                marcador_array++;
                marcador_direita++;
            }
        }
        
        while (marcador_esquerda < tamanho_esquerda) {
            array[marcador_array] = array_esquerda[marcador_esquerda];
            marcador_array++;
            marcador_esquerda++;
        }

        while (marcador_direita < tamanho_direita) {
            array[marcador_array] = array_esquerda[marcador_direita];
            marcador_array++;
            marcador_direita++;
        }
    }
}