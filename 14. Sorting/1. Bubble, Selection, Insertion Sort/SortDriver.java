public class SortDriver {

    // ---------- Bubble Sort ----------
    public static void bubbleSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break; // early stop
        }
    }

    // ---------- Selection Sort ----------
    public static void selectionSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = a[i];
            a[i] = a[minIdx];
            a[minIdx] = temp;
        }
    }

    // ---------- Insertion Sort ----------
    public static void insertionSort(int[] a) {
        int n = a.length;
        for (int i = 1; i < n; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    // ---------- Utility: Print Array ----------
    public static void printArray(String name, int[] a) {
        System.out.print(name + ": ");
        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    // ---------- Main Driver ----------
    public static void main(String[] args) {
        int[] arr1 = {5, 3, 1, 4, 2};
        int[] arr2 = arr1.clone();
        int[] arr3 = arr1.clone();

        bubbleSort(arr1);
        selectionSort(arr2);
        insertionSort(arr3);

        printArray("Bubble Sorted", arr1);
        printArray("Selection Sorted", arr2);
        printArray("Insertion Sorted", arr3);
    }
}