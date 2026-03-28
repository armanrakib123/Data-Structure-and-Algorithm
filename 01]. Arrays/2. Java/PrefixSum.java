import java.util.Arrays;
public class PrefixSum {
    public int[] getPrefixSum(int[] arr) {
    int[] prefix = new int[arr.length];
    prefix[0] = arr[0];
    for (int i = 1; i < arr.length; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
    }
    return prefix;
}
    public static void main(String[] args) {
        PrefixSum main = new PrefixSum();
        int[] arr = {1, 2, 3, 4, 5};
        int[] prefixSum = main.getPrefixSum(arr);
        System.out.println(Arrays.toString(prefixSum));
    }
}