import java.util.HashMap;

public class SubarrayGivenSumNegative {
    public static void main(String[] args) {
        int[] arr = {10, 2, -2, -20, 10};
        int target = -10;

        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        map.put(0, -1); // sum 0 হলে index -1 ধরে নিচ্ছি

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (map.containsKey(sum - target)) {
                System.out.println("Subarray found from index " + (map.get(sum - target) + 1) + " to " + i);
                return;
            }

            map.put(sum, i);
        }

        System.out.println("No subarray found");
    }
}