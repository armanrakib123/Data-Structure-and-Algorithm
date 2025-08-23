public class CountingSort {
    public static void countingSort(int[] arr) {
        int n = arr.length;

        // Find max value
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) max = arr[i];
        }

        // Frequency array
        int[] count = new int[max + 1];

        // Count frequency
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        // Cumulative count
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        // Output array (Stable)
        int[] output = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }

        // Copy back
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 2, 6, 4, 3, 2};
        countingSort(arr);

        for (int x : arr) System.out.print(x + " ");
    }
}