public class MergeSort {

    public static void mergeSort(int[] a) {
        if (a == null || a.length < 2) return;
        int[] temp = new int[a.length];
        mergeSort(a, temp, 0, a.length - 1);
    }

    private static void mergeSort(int[] a, int[] temp, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(a, temp, left, mid);
        mergeSort(a, temp, mid + 1, right);
        merge(a, temp, left, mid, right);
    }

    private static void merge(int[] a, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }
        while (i <= mid) temp[k++] = a[i++];
        while (j <= right) temp[k++] = a[j++];
        for (k = left; k <= right; k++) a[k] = temp[k];
    }


    public static void main(String[] args) {
        int[] arr = {5, 3, 1, 4, 2};
        mergeSort(arr);
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}