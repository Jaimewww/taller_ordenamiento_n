package ed.u2.sorting;

import java.util.Arrays;

public class SortingDemo {
    public static void main(String[] args) {
        // Datasets requeridos por el Taller 5 (Sección 7)
        int[] dataA = {8, 3, 6, 3, 9};      // Caso general
        int[] dataB = {5, 4, 3, 2, 1};      // Inverso
        int[] dataC = {1, 2, 3, 4, 5};      // Ya ordenado
        int[] dataD = {2, 2, 2, 2};         // Duplicados
        int[] dataE = {9, 1, 8, 2};         // Caso pequeño aleatorio

        System.out.println("=== DEMOSTRACIÓN TALLER 5 ===");

        // Probamos cada algoritmo con una copia de los datos (para no afectar al siguiente)
        testAlgorithm("Insertion Sort", dataA, dataB, dataC, dataD, dataE);
        testAlgorithm("Selection Sort", dataA, dataB, dataC, dataD, dataE);
        testAlgorithm("Bubble Sort", dataA, dataB, dataC, dataD, dataE);
    }

    private static void testAlgorithm(String algorithmName, int[]... datasets) {
        System.out.println("\n**************************************************");
        System.out.println(" PRUEBAS CON: " + algorithmName);
        System.out.println("**************************************************");

        char datasetLabel = 'A';
        for (int[] originalData : datasets) {
            // Clonamos el arreglo para que el ordenamiento sea 'in-place' sobre la copia
            // y no afecte a las pruebas de los otros algoritmos.
            int[] data = Arrays.copyOf(originalData, originalData.length);

            System.out.println("\nDataset " + datasetLabel + ": " + Arrays.toString(originalData));

            switch (algorithmName) {
                case "Insertion Sort":
                    InsertionSort.sort(data);
                    break;
                case "Selection Sort":
                    SelectionSort.sort(data);
                    break;
                case "Bubble Sort":
                    BubbleSort.sort(data);
                    break;
            }
            datasetLabel++;
        }
    }
}