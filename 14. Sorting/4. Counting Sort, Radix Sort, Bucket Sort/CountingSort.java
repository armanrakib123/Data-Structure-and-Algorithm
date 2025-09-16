import java.util.Arrays;

public class CountingSort {

    public void countSort(int[] arr) {
        int n = arr.length;

        // অ্যারে খালি হলে কিছু করার নেই
        if (n == 0) return;

        // সর্বোচ্চ মান খুঁজে বের করা
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // আউটপুট অ্যারে
        int[] output = new int[n];
        // কাউন্ট অ্যারে (সর্বোচ্চ মান + 1 আকারের)
        int[] count = new int[max + 1];

        // কাউন্ট অ্যারে ইনিশিয়ালাইজ করা
        for (int i = 0; i <= max; i++) {
            count[i] = 0;
        }

        // ইনপুট অ্যারের প্রতিটি উপাদানের গণনা
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        // সঞ্চিত গণনার হিসাব (cumulative count)
        // count[i] তে এখন i বা তার থেকে ছোট কতগুলি উপাদান আছে তার সংখ্যা থাকবে
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        // আউটপুট অ্যারে তৈরি
        // স্থিতিশীলতা নিশ্চিত করতে ইনপুট অ্যারেটি শেষ থেকে শুরু পর্যন্ত ট্র্যাভার্স করা হয়
        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }

        // আউটপুট অ্যারে থেকে উপাদানগুলি মূল অ্যারেতে কপি করা
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1};
        System.out.println("Original array: " + Arrays.toString(arr));

        CountingSort sorter = new CountingSort();
        sorter.countSort(arr);

        System.out.println("Sorted array: " + Arrays.toString(arr));

        int[] arr2 = {1, 4, 1, 2, 7, 5, 2};
        System.out.println("Original array 2: " + Arrays.toString(arr2));
        sorter.countSort(arr2);
        System.out.println("Sorted array 2: " + Arrays.toString(arr2));
    }
}