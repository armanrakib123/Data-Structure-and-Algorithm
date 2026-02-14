import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;

public class BucketSort {

    public void bucketSort(float[] arr) {
        int n = arr.length;
        if (n == 0) return;

        // 1. বালতি তৈরি (এখানে n সংখ্যক বালতি ব্যবহার করা হচ্ছে)
        // ArrayList এর একটি অ্যারে তৈরি করা হচ্ছে
        ArrayList<Float>[] buckets = new ArrayList[n];

        // প্রতিটি বালতিকে ইনিশিয়ালাইজ করা
        for (int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<Float>();
        }

        // 2. বালতিতে বন্টন: ইনপুট উপাদানগুলিকে বালতিতে রাখা
        // উপাদানগুলিকে 0 থেকে n-1 পর্যন্ত ইনডেক্সে ম্যাপ করা
        for (int i = 0; i < n; i++) {
            int bucketIndex = (int) (arr[i] * n); // উদাহরণস্বরূপ: 0.897 * 10 = 8.97 -> 8
            buckets[bucketIndex].add(arr[i]);
        }

        // 3. প্রতিটি বালতি সর্ট করা
        // Collections.sort() ব্যবহার করা হয়েছে, যা TimSort (MergeSort/InsertionSort এর হাইব্রিড) ব্যবহার করে
        for (int i = 0; i < n; i++) {
            Collections.sort(buckets[i]);
        }

        // 4. বালতি থেকে উপাদানগুলিকে একত্রিত করে মূল অ্যারেতে রাখা
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (float val : buckets[i]) {
                arr[index++] = val;
            }
        }
    }

    public static void main(String[] args) {
        float[] arr = {0.897f, 0.565f, 0.656f, 0.1234f, 0.665f, 0.3434f};
        System.out.println("Original array: " + Arrays.toString(arr));

        BucketSort sorter = new BucketSort();
        sorter.bucketSort(arr);

        System.out.println("Sorted array: " + Arrays.toString(arr));

        float[] arr2 = {0.4f, 0.1f, 0.9f, 0.6f, 0.2f, 0.7f};
        System.out.println("Original array 2: " + Arrays.toString(arr2));
        sorter.bucketSort(arr2);
        System.out.println("Sorted array 2: " + Arrays.toString(arr2));
    }
}