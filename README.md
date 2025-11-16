# Algorithm-Analyzer
CIT300 Graded Practical Assignment 3:   Algorithm Analyzer – Measuring Performance &amp; Complexity 
import java.util.Random;

public class QuickSort {
    
    // Quick Sort Algorithm
    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }
    
    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
    
    // Generate random array for testing
    public static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10000);
        }
        return arr;
    }
    
    // Copy array to preserve original
    public static int[] copyArray(int[] original) {
        int[] copy = new int[original.length];
        System.arraycopy(original, 0, copy, 0, original.length);
        return copy;
    }
    
    // Measure performance for different input sizes
    public static void measurePerformance() {
        System.out.println("| Algorithm: | Quick Sort |");
        System.out.println("|------------|------------|");
        System.out.println("| Input Size | Time (ms)  |");
        System.out.println("|------------|------------|");
        
        int[] sizes = {100, 500, 1000};
        
        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            int[] arrCopy = copyArray(arr);
            
            // Warm-up run (not measured)
            quickSort(copyArray(arr));
            
            // Actual measurement
            long startTime = System.nanoTime();
            quickSort(arrCopy);
            long endTime = System.nanoTime();
            
            double timeMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("| %-10d | %-10.4f |\n", size, timeMs);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Member 4: Quick Sort Performance Analysis");
        System.out.println("==========================================");
        measurePerformance();
    }
}

