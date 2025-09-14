// নোডের গঠন
class Node {
    int data;
    Node next;

    // কনস্ট্রাকটর
    Node(int data) {
        this.data = data;
        this.next = null; // শুরুতে next পয়েন্টার null থাকবে
    }
}

public class MyLinkedList {
    Node head; // লিস্টের প্রথম নোড

    // Method 1: শেষে নতুন Node যোগ করা (Insertion at the end)
    public void addLast(int data) {
        Node newNode = new Node(data);

        // যদি লিস্ট খালি থাকে, তবে নতুন নোডটিই head হবে
        if (head == null) {
            head = newNode;
            return;
        }

        // শেষ নোডটি খুঁজে বের করার জন্য ট্রাভার্স করা
        Node currentNode = head;
        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }

        // শেষ নোডের সাথে নতুন নোডটি যুক্ত করা
        currentNode.next = newNode;
    }

    // Method 2: শুরুতে নতুন Node যোগ করা (Insertion at the beginning)
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head; // নতুন নোডের next হবে বর্তমান head
        head = newNode;      // নতুন নোডটিই এখন নতুন head
    }

    // Method 3: একটি নির্দিষ্ট ডেটার নোড ডিলিট করা (Deletion by value)
    public void delete(int data) {
        // যদি লিস্ট খালি থাকে
        if (head == null) {
            return;
        }

        // যদি head নোডটিই ডিলিট করতে হয়
        if (head.data == data) {
            head = head.next;
            return;
        }

        // ডিলিট করার নোড এবং তার আগের নোড খুঁজে বের করা
        Node currentNode = head;
        Node previousNode = null;
        while (currentNode != null && currentNode.data != data) {
            previousNode = currentNode;
            currentNode = currentNode.next;
        }

        // যদি ডেটাটি খুঁজে পাওয়া যায়
        if (currentNode != null) {
            previousNode.next = currentNode.next;
        }
    }

    // Method 4: লিস্টটি প্রিন্ট করা
    public void printList() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.data + " -> ");
            currentNode = currentNode.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.printList(); // আউটপুট: 10 -> 20 -> 30 -> null

        list.addFirst(5);
        list.printList(); // আউটপুট: 5 -> 10 -> 20 -> 30 -> null

        list.delete(20);
        list.printList(); // আউটপুট: 5 -> 10 -> 30 -> null
    }
}