public class Array_Rotation {
    public void rotate(int[] nums, int k) {
    k %= nums.length;
    reverse(nums, 0, nums.length - 1);
    reverse(nums, 0, k - 1);
    reverse(nums, k, nums.length - 1);
}
private void reverse(int[] nums, int s, int e) {
    while (s < e) {
        int temp = nums[s];
        nums[s++] = nums[e];
        nums[e--] = temp;
    }
}
    public static void main(String[] args) {
        Array_Rotation main = new Array_Rotation();
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        main.rotate(arr, k);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
