import java.util.ArrayList;
import java.util.List;

public class MyMinHeap {
    private List<Integer> heap;

    public MyMinHeap() {
        this.heap = new ArrayList<>();
    }

    // Helper methods to get indices
    private int getParentIndex(int i) { return (i - 1) / 2; }
    private int getLeftChildIndex(int i) { return 2 * i + 1; }
    private int getRightChildIndex(int i) { return 2 * i + 2; }

    // Swap two nodes
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // Insert a new element (Heapify Up)
    public void insert(int value) {
        heap.add(value);
        int currentIndex = heap.size() - 1;

        // Move the element up until heap property is restored
        while (currentIndex > 0 && heap.get(currentIndex) < heap.get(getParentIndex(currentIndex))) {
            int parentIndex = getParentIndex(currentIndex);
            swap(currentIndex, parentIndex);
            currentIndex = parentIndex;
        }
    }

    // Extract the minimum element (Heapify Down)
    public int extractMin() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }

        int minValue = heap.get(0);
        int lastValue = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastValue);
            heapifyDown(0);
        }

        return minValue;
    }

    private void heapifyDown(int currentIndex) {
        int leftChildIndex = getLeftChildIndex(currentIndex);
        int rightChildIndex = getRightChildIndex(currentIndex);
        int smallestIndex = currentIndex;

        // Find the smallest among the node and its children
        if (leftChildIndex < heap.size() && heap.get(leftChildIndex) < heap.get(smallestIndex)) {
            smallestIndex = leftChildIndex;
        }
        if (rightChildIndex < heap.size() && heap.get(rightChildIndex) < heap.get(smallestIndex)) {
            smallestIndex = rightChildIndex;
        }

        // If the smallest is not the current node, swap and continue heapifying down
        if (smallestIndex != currentIndex) {
            swap(currentIndex, smallestIndex);
            heapifyDown(smallestIndex);
        }
    }

    public static void main(String[] args) {
        MyMinHeap minHeap = new MyMinHeap();
        minHeap.insert(10);
        minHeap.insert(20);
        minHeap.insert(5);
        minHeap.insert(30);

        System.out.println("Removed min element: " + minHeap.extractMin()); // আউটপুট: 5
        System.out.println("Removed min element: " + minHeap.extractMin()); // আউটপুট: 10
    }
}