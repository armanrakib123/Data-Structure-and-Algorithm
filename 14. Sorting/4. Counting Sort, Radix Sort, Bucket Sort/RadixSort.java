import java.util.Arrays;

public class RadixSort {

    // একটি নির্দিষ্ট ডিজিট অনুসারে অ্যারে সর্ট করার জন্য Counting Sort ফাংশন
    // 'exp' ব্যবহার করা হয় বর্তমান ডিজিট স্থান নির্বাচন করতে (যেমন 1, 10, 100...)
    void countSort(int[] arr, int n, int exp) {
        int[] output = new int[n]; // আউটপুট অ্যারে
        int[] count = new int[10]; // ডিজিটের জন্য 0-9 পর্যন্ত কাউন্ট অ্যারে

        Arrays.fill(count, 0); // কাউন্ট অ্যারে ইনিশিয়ালাইজ করা

        // বর্তমান ডিজিট স্থানের জন্য প্রতিটি উপাদানের গণনা
        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        // সঞ্চিত গণনার হিসাব
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // আউটপুট অ্যারে তৈরি
        // স্থিতিশীলতা নিশ্চিত করতে শেষ থেকে শুরু পর্যন্ত ট্র্যাভার্স করা হয়
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        // আউটপুট অ্যারে থেকে উপাদানগুলি মূল অ্যারেতে কপি করা
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    // Radix Sort ফাংশন
    public void radixSort(int[] arr) {
        int n = arr.length;
        if (n == 0) return;

        // সর্বোচ্চ মান খুঁজে বের করা যাতে সর্বোচ্চ ডিজিট সংখ্যা নির্ধারণ করা যায়
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // exp = 1, 10, 100... এর জন্য Counting Sort কল করা
        // exp হলো বর্তমান ডিজিট স্থান
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, n, exp);
        }
    }

    public static void main(String[] args) {
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
        System.out.println("Original array: " + Arrays.toString(arr));

        RadixSort sorter = new RadixSort();
        sorter.radixSort(arr);

        System.out.println("Sorted array: " + Arrays.toString(arr));

        int[] arr2 = {121, 432, 564, 23, 1, 45, 788};
        System.out.println("Original array 2: " + Arrays.toString(arr2));
        sorter.radixSort(arr2);
        System.out.println("Sorted array 2: " + Arrays.toString(arr2));
    }
}