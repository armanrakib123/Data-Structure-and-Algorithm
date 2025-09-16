import java.util.Arrays;

public class MergeSort {

    // প্রধান mergeSort ফাংশন
    public void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            // মাঝের ইনডেক্স খুঁজে বের করা
            int mid = left + (right - left) / 2;

            // বাম অর্ধেক সর্ট করা
            mergeSort(arr, left, mid);
            // ডান অর্ধেক সর্ট করা
            mergeSort(arr, mid + 1, right);

            // দুটি সর্টেড অর্ধেককে একত্রিত করা
            merge(arr, left, mid, right);
        }
    }

    // দুটি সর্টেড সাব-অ্যারেকে একত্রিত করার ফাংশন
    private void merge(int[] arr, int left, int mid, int right) {
        // দুটি টেম্পোরারি অ্যারের আকার গণনা করা
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // টেম্পোরারি অ্যারে তৈরি করা
        int[] L = new int[n1];
        int[] R = new int[n2];

        // ডেটা টেম্পোরারি অ্যারেতে কপি করা
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        // টেম্পোরারি অ্যারেগুলোকে একত্রিত করে মূল অ্যারেতে রাখা
        int i = 0, j = 0; // L এবং R অ্যারের প্রাথমিক ইনডেক্স
        int k = left;     // মূল অ্যারের প্রাথমিক ইনডেক্স

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // L অ্যারেতে বাকি থাকা উপাদানগুলো কপি করা
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // R অ্যারেতে বাকি থাকা উপাদানগুলো কপি করা
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original array: " + Arrays.toString(arr));

        MergeSort sorter = new MergeSort();
        sorter.mergeSort(arr, 0, arr.length - 1);

        System.out.println("Sorted array: " + Arrays.toString(arr));

        int[] arr2 = {5, 2, 8, 1, 9, 4};
        System.out.println("Original array 2: " + Arrays.toString(arr2));
        sorter.mergeSort(arr2, 0, arr2.length - 1);
        System.out.println("Sorted array 2: " + Arrays.toString(arr2));
    }
}