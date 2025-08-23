public class MergeSort {

    // Merge Sort ফাংশন
    public static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return; // Base case: 1 element already sorted

        int mid = left + (right - left) / 2;

        // Divide
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        // Conquer (Merge)
        merge(arr, left, mid, right);
    }

    // Merge ফাংশন
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Temporary arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Merge
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        // Copy বাকি অংশ
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ড্রাইভার কোড
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Before sorting:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        mergeSort(arr, 0, arr.length - 1);

        System.out.println("After sorting:");
        for (int x : arr) System.out.print(x + " ");
    }
}