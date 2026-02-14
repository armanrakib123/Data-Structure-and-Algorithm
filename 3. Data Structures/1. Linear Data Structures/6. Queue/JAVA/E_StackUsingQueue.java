import java.util.LinkedList;
import java.util.Queue;

public class E_StackUsingQueue {
    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    public void push(int x) {
        q2.offer(x);

        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        if (q1.isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }

        return q1.poll();
    }

    public int top() {
        if (q1.isEmpty()) return -1;
        return q1.peek();
    }

    public boolean isEmpty() {
        return q1.isEmpty();
    }

    public static void main(String[] args) {
        E_StackUsingQueue s = new E_StackUsingQueue();
        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println(s.pop());
        s.push(40);
        System.out.println(s.top());
    }
}