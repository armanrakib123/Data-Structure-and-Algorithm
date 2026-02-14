public class C_LinearQueue {
    int size;
    int front, rear;
    int[] queue;

    public C_LinearQueue(int size) {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    public void enqueue(int value) {
        if (rear == size) {
            System.out.println("Queue is Full (Overflow)");
        } else {
            queue[rear] = value;
            rear++;
            System.out.println("Enqueued: " + value);
        }
    }

    public void dequeue() {
        if (front == rear) {
            System.out.println("Queue is Empty (Underflow)");
        } else {
            System.out.println("Dequeued: " + queue[front]);
            front++;
        }
    }

    public void peek() {
        if (front == rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front Element: " + queue[front]);
        }
    }

    public void display() {
        if (front == rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i < rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }


    public boolean isEmpty() {
        return front == rear;
    }


    public boolean isFull() {
        return rear == size;
    }


    public static void main(String[] args) {
        C_LinearQueue q = new C_LinearQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();

        q.dequeue();
        q.display();

        q.peek();

        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);
        q.display();
    }
}
