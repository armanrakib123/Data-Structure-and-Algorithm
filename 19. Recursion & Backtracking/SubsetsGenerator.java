import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class SubsetsGenerator {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentSubset = new ArrayList<>();
        // এখানে সর্টিং ঐচ্ছিক, যদি সদৃশ উপসেট এড়ানো একটি উদ্বেগের বিষয় হয়
        // Arrays.sort(nums); // যদি ইনপুট সদৃশ উপাদান থাকতে পারে এবং সেগুলিকে হ্যান্ডেল করতে চান

        findSubsets(nums, 0, currentSubset, result);
        return result;
    }

    private void findSubsets(int[] nums, int index, List<Integer> currentSubset, List<List<Integer>> result) {
        // প্রতিটি রিকার্সিভ কল একটি বৈধ উপসেটকে প্রতিনিধিত্ব করে
        result.add(new ArrayList<>(currentSubset));

        // বর্তমান ইনডেক্স থেকে শুরু করে প্রতিটি উপাদান যোগ করার চেষ্টা করুন
        for (int i = index; i < nums.length; i++) {
            currentSubset.add(nums[i]); // উপাদান যোগ করা হলো
            findSubsets(nums, i + 1, currentSubset, result); // পরবর্তী উপাদানের জন্য রিকার্সিভ কল
            currentSubset.remove(currentSubset.size() - 1); // ব্যাকট্র্যাক: উপাদান সরিয়ে ফেলা হলো
        }
    }

    public static void main(String[] args) {
        SubsetsGenerator generator = new SubsetsGenerator();
        int[] nums = {1, 2, 3};
        List<List<Integer>> allSubsets = generator.subsets(nums);

        System.out.println("All subsets of " + Arrays.toString(nums) + ":");
        for (List<Integer> subset : allSubsets) {
            System.out.println(subset);
        }
        /*
        Output:
        []
        [1]
        [1, 2]
        [1, 2, 3]
        [1, 3]
        [2]
        [2, 3]
        [3]
        */
    }
}