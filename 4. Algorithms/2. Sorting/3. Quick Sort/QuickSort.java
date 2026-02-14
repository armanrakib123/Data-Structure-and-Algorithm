import java.util.Arrays;

public class QuickSort {

    // প্রধান quickSort ফাংশন
    public void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // পার্টিশন ইনডেক্স পাওয়া
            int pi = partition(arr, low, high);

            // পিভটের বাম এবং ডান দিকের সাব-অ্যারেতে রিকার্সিভলি সর্ট করা
            quickSort(arr, low, pi - 1);  // বাম সাব-অ্যারে
            quickSort(arr, pi + 1, high); // ডান সাব-অ্যারে
        }
    }

    // পার্টিশন ফাংশন
    // এটি অ্যারেটিকে পিভটের সাপেক্ষে বিভক্ত করে এবং পিভটের সঠিক অবস্থান রিটার্ন করে
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // শেষ উপাদানকে পিভট হিসাবে নির্বাচন করা
        int i = (low - 1);     // ছোট উপাদানের ইনডেক্স

        for (int j = low; j < high; j++) {
            // যদি বর্তমান উপাদান পিভটের চেয়ে ছোট বা সমান হয়
            if (arr[j] <= pivot) {
                i++;

                // arr[i] এবং arr[j] অদলবদল করা
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // arr[i+1] এবং arr[high] (পিভট) অদলবদল করা
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // পিভটের সঠিক অবস্থান রিটার্ন করা
    }

    public static void main(String[] args) {
        int[] arr = {10, 80, 30, 90, 40, 50, 70};
        System.out.println("Original array: " + Arrays.toString(arr));

        QuickSort sorter = new QuickSort();
        sorter.quickSort(arr, 0, arr.length - 1);

        System.out.println("Sorted array: " + Arrays.toString(arr));

        int[] arr2 = {5, 2, 8, 1, 9, 4};
        System.out.println("Original array 2: " + Arrays.toString(arr2));
        sorter.quickSort(arr2, 0, arr2.length - 1);
        System.out.println("Sorted array 2: " + Arrays.toString(arr2));
    }
}