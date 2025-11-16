import java.util.Arrays;
import java.util.Random;

public class Member3_BubbleSort {

    // The required input sizes for this assignment
    private static final int[] INPUT_SIZES = {100, 500, 1000};
    private static final Random RAND = new Random();

    public static void main(String[] args) {
        System.out.println("--- CIT300 Practical 3: Member 3 (Bubble Sort) ---");
        runAssignment();
    }
    
    public static void runAssignment() {
        System.out.println("Algorithm: Bubble Sort");
        System.out.println("--------------------------------");
        System.out.printf("%-12s | %s%n", "Input Size", "Time (ms)");
        System.out.println("--------------------------------");

        for (int size : INPUT_SIZES) {
            // Use a FRESH COPY for each test to ensure the array is unsorted every time.
            int[] data = generateRandomArray(size);
            int[] arrayToSort = Arrays.copyOf(data, data.length);

            long startTime = System.nanoTime();
            // Call the algorithm
            bubbleSort(arrayToSort);
            long endTime = System.nanoTime();

            double durationMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("%-12d | %.2f%n", size, durationMs);
        }
        System.out.println("--------------------------------");
    }
    
    /**
     * Sorts an array using the Bubble Sort algorithm. (O(n^2) average/worst case)
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Helper method
    public static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = RAND.nextInt(10000); 
        }
        return arr;
    }
}