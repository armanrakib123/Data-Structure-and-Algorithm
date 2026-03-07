public class B_MyQueue {
    private int[] arr;
    private int front;
    private int rear;
    private int capacity;
    private int currentSize;

    // Constructor to initialize the queue
    public B_MyQueue(int size) {
        this.arr = new int[size];
        this.capacity = size;
        this.front = 0;
        this.rear = -1;
        this.currentSize = 0;
    }

    // 1. Enqueue operation (add item to the end)
    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Queue is full! Cannot add item.");
            return;
        }
        // rear কে বৃত্তাকারে ঘোরানোর জন্য মডিউলাস (%) ব্যবহার করা হয়
        rear = (rear + 1) % capacity;
        arr[rear] = item;
        currentSize++;
        System.out.println(item + " added to the queue");
    }

    // 2. Dequeue operation (remove item from the front)
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot remove item.");
            return -1; // বা Exception থ্রো করা যায়
        }
        int dequeuedItem = arr[front];
        // front কে বৃত্তাকারে ঘোরানো হয়
        front = (front + 1) % capacity;
        currentSize--;
        return dequeuedItem;
    }

    // 3. Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return arr[front];
    }

    // Helper method to check if the queue is full
    public boolean isFull() {
        return currentSize == capacity;
    }

    // Helper method to check if the queue is empty
    public boolean isEmpty() {
        return currentSize == 0;
    }

    public static void main(String[] args) {
        B_MyQueue queue = new B_MyQueue(3);

        queue.enqueue(10); // 10 added
        queue.enqueue(20); // 20 added
        queue.enqueue(30); // 30 added
        queue.enqueue(40); // Queue is full!

        System.out.println("Front element is: " + queue.peek()); // Front element is: 10

        System.out.println("Dequeued element: " + queue.dequeue()); // Dequeued element: 10
        System.out.println("Front element is now: " + queue.peek()); // Front element is now: 20

        queue.enqueue(50); // 50 added
        System.out.println("Dequeued element: " + queue.dequeue()); // Dequeued element: 20
    }
}