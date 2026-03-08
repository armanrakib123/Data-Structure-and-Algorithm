public class Two_Pointers {
    public boolean hasPairWithSum(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    while (left < right) {
        int sum = arr[left] + arr[right];
        if (sum == target) return true;
        if (sum < target) left++; else right--;
    }
    return false;
}
    public static void main(String[] args) {
        Two_Pointers main = new Two_Pointers();
        int[] arr = {1, 2, 3, 4, 5};
        int target = 7;
        System.out.println(main.hasPairWithSum(arr, target));
    }
}
