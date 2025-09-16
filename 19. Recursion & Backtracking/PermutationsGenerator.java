import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class PermutationsGenerator {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentPermutation = new ArrayList<>();
        boolean[] used = new boolean[nums.length]; // ট্র্যাক করার জন্য কোন উপাদান ব্যবহার করা হয়েছে

        findPermutations(nums, currentPermutation, used, result);
        return result;
    }

    private void findPermutations(int[] nums, List<Integer> currentPermutation, boolean[] used, List<List<Integer>> result) {
        // বেস কেইস: যদি বর্তমান পার্মুটেশনের আকার nums এর আকারের সমান হয়
        if (currentPermutation.size() == nums.length) {
            result.add(new ArrayList<>(currentPermutation)); // একটি সম্পূর্ণ পার্মুটেশন পাওয়া গেছে
            return;
        }

        // প্রতিটি উপাদান চেষ্টা করুন
        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) { // যদি উপাদানটি এখনো ব্যবহার করা না হয়
                used[i] = true; // ব্যবহার করা হয়েছে চিহ্নিত করুন
                currentPermutation.add(nums[i]); // পার্মুটেশনে যোগ করুন

                findPermutations(nums, currentPermutation, used, result); // পরবর্তী উপাদানের জন্য রিকার্সিভ কল

                // ব্যাকট্র্যাক: উপাদান সরিয়ে ফেলুন এবং অব্যবহৃত চিহ্নিত করুন
                currentPermutation.remove(currentPermutation.size() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        PermutationsGenerator generator = new PermutationsGenerator();
        int[] nums = {1, 2, 3};
        List<List<Integer>> allPermutations = generator.permute(nums);

        System.out.println("All permutations of " + Arrays.toString(nums) + ":");
        for (List<Integer> perm : allPermutations) {
            System.out.println(perm);
        }
        /*
        Output:
        [1, 2, 3]
        [1, 3, 2]
        [2, 1, 3]
        [2, 3, 1]
        [3, 1, 2]
        [3, 2, 1]
        */
    }
}