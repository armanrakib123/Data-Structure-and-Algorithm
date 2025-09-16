import java.util.Arrays;

public class FibonacciTabulation {
    public int fib(int n) {
        if (n <= 1) {
            return n;
        }

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        FibonacciTabulation f = new FibonacciTabulation();
        int n = 10;
        System.out.println("Fibonacci of " + n + " (tabulation): " + f.fib(n)); // Output: 55

        n = 40; // বড় ইনপুট দিয়েও এটি দ্রুত কাজ করবে
        System.out.println("Fibonacci of " + n + " (tabulation): " + f.fib(n)); // Output: 102334155
    }
}