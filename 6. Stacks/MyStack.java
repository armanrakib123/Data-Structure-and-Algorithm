public class MyStack {
    private int[] arr;
    private int top;
    private int capacity;

    // Constructor to initialize the stack
    MyStack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1; // শুরুতে স্ট্যাক খালি, তাই top এর ইনডেক্স -1
    }

    // 1. Push operation
    public void push(int item) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push item.");
            return;
        }
        top++;
        arr[top] = item;
        System.out.println("Pushed " + item);
    }

    // 2. Pop operation
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Stack is empty.");
            return -1; // বা Exception থ্রো করা যায়
        }
        int poppedItem = arr[top];
        top--;
        return poppedItem;
    }

    // 3. Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return arr[top];
    }

    // Helper method to check if the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Helper method to check if the stack is full
    public boolean isFull() {
        return top == capacity - 1;
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack(3);

        stack.push(1); // Pushed 1
        stack.push(2); // Pushed 2
        stack.push(3); // Pushed 3
        stack.push(4); // Stack Overflow!

        System.out.println("Top element is: " + stack.peek()); // Top element is: 3

        System.out.println("Popped element: " + stack.pop()); // Popped element: 3
        System.out.println("Popped element: " + stack.pop()); // Popped element: 2

        System.out.println("Is stack empty? " + stack.isEmpty()); // Is stack empty? false
    }
}