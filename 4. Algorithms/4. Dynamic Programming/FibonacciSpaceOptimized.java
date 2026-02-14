public class FibonacciSpaceOptimized {
    public int fib(int n) {
        if (n <= 1) {
            return n;
        }

        int a = 0; // F(i-2)
        int b = 1; // F(i-1)
        int c = 0; // F(i)

        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String[] args) {
        FibonacciSpaceOptimized f = new FibonacciSpaceOptimized();
        int n = 10;
        System.out.println("Fibonacci of " + n + " (space optimized): " + f.fib(n)); // Output: 55

        n = 40;
        System.out.println("Fibonacci of " + n + " (space optimized): " + f.fib(n)); // Output: 102334155
    }
}