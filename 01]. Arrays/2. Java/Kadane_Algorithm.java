public class Kadane_Algorithm {
    public int maxSubArray(int[] nums) {
    int maxSoFar = nums[0], currentSum = nums[0];
    for (int i = 1; i < nums.length; i++) {
        currentSum = Math.max(nums[i], currentSum + nums[i]);
        maxSoFar = Math.max(maxSoFar, currentSum);
    }
    return maxSoFar;
}
    public static void main(String[] args) {
        Kadane_Algorithm main = new Kadane_Algorithm();
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(main.maxSubArray(arr));
    }
}
