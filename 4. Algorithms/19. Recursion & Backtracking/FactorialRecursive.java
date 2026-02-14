public class FactorialRecursive {

    public long calculateFactorial(int n) {
        // বেস কেইস: যখন n 0 হয়, 1 ফেরত দিন
        if (n == 0) {
            return 1;
        }
        // রিকার্সিভ কেইস: n * (n-1)!
        return n * calculateFactorial(n - 1);
    }

    public static void main(String[] args) {
        FactorialRecursive fr = new FactorialRecursive();
        int num = 5;
        System.out.println("Factorial of " + num + " is: " + fr.calculateFactorial(num)); // Output: 120

        num = 0;
        System.out.println("Factorial of " + num + " is: " + fr.calculateFactorial(num)); // Output: 1
    }
}