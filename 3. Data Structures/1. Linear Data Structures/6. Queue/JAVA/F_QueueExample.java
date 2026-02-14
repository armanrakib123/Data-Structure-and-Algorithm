class LinearQueue {
    int front, rear;
    int size;
    int[] queue;

    LinearQueue(int size) {
        this.size = size;
        front = 0;
        rear = -1;
        queue = new int[size];
    }

    boolean isFull() {
        return rear == size - 1;
    }

    boolean isEmpty() {
        return front > rear;
    }

    void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot insert " + data);
            return;
        }
        rear++;
        queue[rear] = data;
        System.out.println(data + " inserted into the queue.");
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return -1;
        }
        int removed = queue[front];
        front++;
        System.out.println(removed + " removed from the queue.");
        return removed;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Nothing to peek.");
            return -1;
        }
        return queue[front];
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}
public class F_QueueExample{
    public static void main(String[] args) {
        LinearQueue q = new LinearQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.display();

        q.dequeue();
        q.dequeue();

        q.display();

        System.out.println("Front element is: " + q.peek());
    }
}
