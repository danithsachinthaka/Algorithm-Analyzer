import java.util.Arrays;
import java.util.Random;

public class BinarySearch {

    public static int[] generateArray(int size) {
        Random r = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = r.nextInt(10000);
        return arr;
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }

    public static double measure(Runnable algorithm) {
        long start = System.nanoTime();
        algorithm.run();
        return (System.nanoTime() - start) / 1_000_000.0;
    }

    public static void main(String[] args) {
        int[] sizes = {100, 500, 1000};
        Random rand = new Random();

        System.out.println("Algorithm: Binary Search");
        System.out.println("-------------------------");
        System.out.println("Size   | Time (ms)");
        System.out.println("-------------------------");

        for (int size : sizes) {
            int[] arr = generateArray(size);
            Arrays.sort(arr);
            int target = arr[rand.nextInt(size)];

            double time = measure(new Runnable() {
                @Override
                public void run() {
                    binarySearch(arr, target);
                }
            });

            System.out.printf("%-6d | %.4f ms%n", size, time);
        }
    }
}
