//Two Pointer টেকনিক হলো ডেটা স্ট্রাকচার এবং অ্যালগরিদমের একটি অত্যন্ত শক্তিশালী এবং সময়-সাশ্রয়ী (Time-efficient) পদ্ধতি।
// এটি সাধারণত কোনো লিনিয়ার ডেটা স্ট্রাকচার যেমন অ্যারে (Array), স্ট্রিং (String) বা লিংকড লিস্ট (Linked List) এ ব্যবহার করা হয়।

import java.util.Arrays;

public class TwoPointers {
    public static int[] twoSumSorted(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int currentSum = arr[left] + arr[right];


            if (currentSum == target) {
                return new int[]{left, right};    // উত্তর পাওয়া গেছে
            } else if (currentSum < target) {
                left++;              // যোগফল ছোট, তাই বড় সংখ্যা দরকার (সর্টেড অ্যারে অনুযায়ী ডানে যাওয়া)
            } else {
                right--;          // যোগফল বড়, তাই ছোট সংখ্যা দরকার (বামে আসা)
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        System.out.println("Smallest subarray length: " + Arrays.toString(twoSumSorted(arr, target)));
    }
}