import java.util.Stack;

public class BuiltInStackExample {
    public static void main(String[] args) {
        // একটি Integer ধরনের স্ট্যাক তৈরি করা হলো
        Stack<Integer> plates = new Stack<>();

        // 1. Push অপারেশন
        plates.push(10);
        plates.push(20);
        plates.push(30);
        System.out.println("Stack after pushes: " + plates); // আউটপুট: [10, 20, 30]

        // 2. Pop অপারেশন
        int removedItem = plates.pop();
        System.out.println("Popped item: " + removedItem); // আউটপুট: 30
        System.out.println("Stack after pop: " + plates); // আউটপুট: [10, 20]

        // 3. Peek অপারেশন
        int topItem = plates.peek();
        System.out.println("Top item: " + topItem); // আউটপুট: 20

        // 4. isEmpty অপারেশন
        boolean isEmpty = plates.isEmpty();
        System.out.println("Is the stack empty? " + isEmpty); // আউটপুট: false
    }
}