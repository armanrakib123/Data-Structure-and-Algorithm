import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        // 1. Min-Heap (ডিফল্ট)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(10);
        minHeap.add(20);
        minHeap.add(5);

        System.out.println("Min-Heap root (peek): " + minHeap.peek()); // আউটপুট: 5
        System.out.println("Removed min element: " + minHeap.poll()); // আউটপুট: 5
        System.out.println("New root: " + minHeap.peek()); // আউটপুট: 10

        // 2. Max-Heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(10);
        maxHeap.add(20);
        maxHeap.add(5);

        System.out.println("\nMax-Heap root (peek): " + maxHeap.peek()); // আউটপুট: 20
        System.out.println("Removed max element: " + maxHeap.poll()); // আউটপুট: 20
        System.out.println("New root: " + maxHeap.peek()); // আউটপুট: 10
    }
}