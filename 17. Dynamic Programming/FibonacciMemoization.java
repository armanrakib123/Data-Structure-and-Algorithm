import java.util.Arrays;

public class FibonacciMemoization {
    private int[] memo;

    public int fib(int n) {
        memo = new int[n + 1];
        Arrays.fill(memo, -1); // -1 মানে এখনো গণনা করা হয়নি

        return fibMemo(n);
    }

    private int fibMemo(int n) {
        if (n <= 1) {
            return n;
        }

        // যদি ইতিমধ্যে গণনা করা হয়ে থাকে, তবে সংরক্ষিত মানটি ফেরত দিন
        if (memo[n] != -1) {
            return memo[n];
        }

        // গণনা করুন এবং সংরক্ষণ করুন
        memo[n] = fibMemo(n - 1) + fibMemo(n - 2);
        return memo[n];
    }

    public static void main(String[] args) {
        FibonacciMemoization f = new FibonacciMemoization();
        int n = 10;
        System.out.println("Fibonacci of " + n + " (memoization): " + f.fib(n)); // Output: 55

        n = 40; // বড় ইনপুট দিয়েও এটি দ্রুত কাজ করবে
        System.out.println("Fibonacci of " + n + " (memoization): " + f.fib(n)); // Output: 102334155
    }
}