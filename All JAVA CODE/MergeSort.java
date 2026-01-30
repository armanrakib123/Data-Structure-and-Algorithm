public class MergeSort {
    // মূল Divide ফাংশন
    public void sort(int[] arr, int left, int right) {
        if (left < right) {
            // ১. মধ্যবিন্দু বের করা (Divide)
            int mid = left + (right - left) / 2;

            // ২. বাম এবং ডান পাশ আলাদাভাবে সর্ট করা (Conquer)
            sort(arr, left, mid);
            sort(arr, mid + 1, right);

            // ৩. সর্ট করা অংশগুলো জোড়া লাগানো (Combine)
            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        // মার্জিং লজিক
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        new MergeSort().sort(arr, 0, arr.length - 1);
        for (int i : arr) System.out.print(i + " ");      // Output: 5 6 7 11 12 13
    }
}