import java.util.Arrays;

public class C_Insertion_Sort{

    public static void insertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6};
        System.out.println("সর্টিংয়ের আগে: " + Arrays.toString(arr));

        insertionSort(arr);

        System.out.println("সর্টিংয়ের পরে: " + Arrays.toString(arr));
    }
}