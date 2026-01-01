class Node {
    int data;     // ডেটা রাখার জন্য ভ্যারিয়েবল
    Node next;    // পরবর্তী নোডের রেফারেন্স রাখার জন্য

    // কনস্ট্রাক্টর
    public Node(int data) {
        this.data = data;
        this.next = null; // ডিফল্টভাবে next পয়েন্টার null থাকে
    }
}

public class MyLinkedList {
    Node head; // লিঙ্কড লিস্টের প্রথম নোড (হেড)

    // মেথড ১: লিস্টের শেষে একটি নতুন নোড যোগ করা
    public void insert(int data) {
        Node newNode = new Node(data);

        // যদি লিস্ট খালি থাকে, তবে নতুন নোডটিই হেড হবে
        if (head == null) {
            head = newNode;
        } else {
            // অন্যথায়, লিস্টের শেষ পর্যন্ত যাও
            Node last = head;
            while (last.next != null) {
                last = last.next;
            }
            // শেষ নোডের next-এ নতুন নোডটি যোগ করো
            last.next = newNode;
        }
    }

    // মেথড ২: লিঙ্কড লিস্টের সকল উপাদান প্রদর্শন করা
    public void display() {
        Node current = head;
        if (current == null) {
            System.out.println("লিঙ্কড লিস্টটি খালি।");
            return;
        }
        System.out.print("লিঙ্কড লিস্ট: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next; // পরবর্তী নোডে যাও
        }
        System.out.println("NULL");
    }

    // মেথড ৩: একটি নির্দিষ্ট ডেটা ডিলিট করা
    public void delete(int key) {
        Node current = head, prev = null;

        // কেস ১: যদি হেড নোডেই ডিলিট করার ডেটাটি থাকে
        if (current != null && current.data == key) {
            head = current.next; // হেড পরিবর্তন করে দাও
            System.out.println(key + " কে ডিলিট করা হয়েছে।");
            return;
        }

        // কেস ২: অন্য কোনো নোডে ডেটাটি খোঁজা
        while (current != null && current.data != key) {
            prev = current;
            current = current.next;
        }

        // যদি ডেটাটি পাওয়া যায়
        if (current != null) {
            prev.next = current.next; // লিঙ্কটি পরিবর্তন করে বর্তমান নোডকে বাদ দাও
            System.out.println(key + " কে ডিলিট করা হয়েছে।");
        }

        // যদি ডেটাটি খুঁজে পাওয়া না যায়
        if (current == null) {
            System.out.println(key + " লিস্টে খুঁজে পাওয়া যায়নি।");
        }
    }


    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        // কিছু ডেটা ইনসার্ট করা
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        // পুরো লিস্ট প্রদর্শন করা
        list.display(); // আউটপুট: 10 -> 20 -> 30 -> 40 -> NULL

        // একটি ডেটা ডিলিট করা (মাঝখান থেকে)
        list.delete(30);
        list.display(); // আউটপুট: 10 -> 20 -> 40 -> NULL

        // প্রথম ডেটা ডিলিট করা
        list.delete(10);
        list.display(); // আউটপুট: 20 -> 40 -> NULL

        // যে ডেটা লিস্টে নেই, তা ডিলিট করার চেষ্টা
        list.delete(100); // আউটপুট: 100 লিস্টে খুঁজে পাওয়া যায়নি।
    }
}