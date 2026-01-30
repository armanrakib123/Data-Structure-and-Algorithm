//Fast and Slow Pointer টেকনিক (যাকে Hare and Tortoise Algorithm-ও বলা হয়) হলো টু-পয়ন্টার টেকনিকের একটি বিশেষ ধরন।
//এখানে দুটি পয়েন্টার আলাদা গতিতে (Speed) একটি লিনিয়ার ডেটা স্ট্রাকচারের (যেমন: Linked List বা Array) ওপর দিয়ে চলাচল করে।
//সাধারণত, Slow Pointer একবারে ১টি ঘর যায় এবং Fast Pointer একবারে ২টি ঘর অতিক্রম করে।
//
//        ১. কেন এটি ব্যবহার করা হয়?
//এই টেকনিকটি মূলত দুটি প্রধান সমস্যার সমাধানে ম্যাজিকের মতো কাজ করে:
//
//Detecting Cycles: কোনো লিংকড লিস্ট বা সিকোয়েন্সে লুপ বা সাইকেল আছে কি না তা বের করতে।
//
//Finding Middle: লিংকড লিস্টের ঠিক মা


class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}

public class Fast_Slow_Pointer{

    // ১. মাঝখানের নোড খুঁজে বের করার ফাংশন
    public static ListNode findMiddle(ListNode head) {
        if (head == null) return null;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;         // ১ ধাপ আগাবে
            fast = fast.next.next;    // ২ ধাপ আগাবে
        }
        return slow; // ফাস্ট শেষে পৌঁছালে স্লো থাকবে মাঝখানে
    }

    // ২. সাইকেল বা লুপ আছে কি না তা চেক করার ফাংশন
    public static boolean hasCycle(ListNode head) {
        if (head == null) return false;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true; // স্লো এবং ফাস্ট এক জায়গায় মিলিত হয়েছে
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // একটি লিংকড লিস্ট তৈরি করি: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        // ২. মিডল নোড চেক করা
        ListNode middle = findMiddle(head);
        System.out.println("Middle Node Value: " + (middle != null ? middle.val : "None"));

        // ৩. সাইকেল চেক করা (এখন কোনো সাইকেল নেই)
        System.out.println("Has Cycle? " + hasCycle(head));

        // ৪. একটি সাইকেল তৈরি করি: 5 এর পরের নোড হবে 3
        head.next.next.next.next.next = head.next.next;
        System.out.println("After creating a loop, Has Cycle? " + hasCycle(head));
    }
}