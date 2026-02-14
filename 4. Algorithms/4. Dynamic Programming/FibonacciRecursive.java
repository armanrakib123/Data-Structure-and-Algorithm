public class FibonacciRecursive {
    public int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        FibonacciRecursive f = new FibonacciRecursive();
        int n = 10;
        System.out.println("Fibonacci of " + n + " (recursive): " + f.fib(n)); // Output: 55
    }
}