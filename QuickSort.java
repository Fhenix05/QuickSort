public class QuickSort {

    public static void quickSort(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int indiceParticion = particion(arr, inicio, fin);

            quickSort(arr, inicio, indiceParticion - 1);
            quickSort(arr, indiceParticion + 1, fin);
        }
    }

    private static int particion(int[] arr, int inicio, int fin) {
        int pivote = arr[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arr[j] <= pivote) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        int[] numeros = { 10, 7, 8, 9, 1, 5 };
        quickSort(numeros, 0, numeros.length - 1);

        System.out.println("Arreglo ordenado:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
    }
}
