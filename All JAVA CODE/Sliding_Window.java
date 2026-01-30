//Sliding Window হলো একটি অত্যন্ত কার্যকর অপ্টিমাইজেশন টেকনিক, যা মূলত অ্যারে বা স্ট্রিংয়ের সাব-অ্যারে (Subarray) বা সাব-স্ট্রিং (Substring) সংক্রান্ত সমস্যা সমাধানে ব্যবহৃত হয়।
// এর মূল উদ্দেশ্য হলো নেস্টেড লুপ (O(n^2)) পরিহার করে মাত্র একটি লুপে (O(n)) কাজ শেষ করা।



public class Sliding_Window {
    public static int Fixed_Sliding_Window(int[] arr, int k) {
        int n = arr.length;
        if (n < k) return -1;

        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }


        int max_sum = windowSum;


        for (int i = k; i < n; i++) {
            // উইন্ডোতে নতুন এলিমেন্ট যোগ এবং পেছনেরটি বিয়োগ
            windowSum += arr[i] - arr[i - k];

//            windowSum = (8 + 1 - 2) = 7;
//            windowSum = (7 + 3 - 1) = 9;
//            windowSum = (9 + 2 - 5) = 6;

            max_sum = Math.max(max_sum, windowSum);

//            max_sum = Math.max(8 , 7);
//            max_sum = Math.max(7 , 9);
//            max_sum = Math.max(9 ,6);

        }

        return max_sum;
    }


    static int Variable_Sliding_Window(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right]; // expand window

            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left]; // shrink window
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }



    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int[] nums = {2,3,1,2,4,3};
        int target = 7;

        System.out.println("Maximum sum: " + Fixed_Sliding_Window(arr, k));  // আউটপুট: ৯ (5+1+3)
        System.out.println("Smallest subarray length: "+ Variable_Sliding_Window(target, nums));
    }
}
