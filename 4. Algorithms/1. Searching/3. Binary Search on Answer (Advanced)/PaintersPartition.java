public class PaintersPartition {
    public static boolean check(int[] arr, int k, int mid) {
        int painters = 1, sum = 0;
        for (int len : arr) {
            if (sum + len <= mid) {
                sum += len;
            } else {
                painters++;
                sum = len;
                if (painters > k) return false;
            }
        }
        return true;
    }

    public static int splitArray(int[] arr, int k) {
        int low = 0, high = 0, ans = -1;
        for (int x : arr) {
            low = Math.max(low, x);
            high += x;
        }

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (check(arr, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int k = 2;
        System.out.println(splitArray(arr, k));
    }
}
