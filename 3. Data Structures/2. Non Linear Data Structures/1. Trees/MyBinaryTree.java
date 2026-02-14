// বাইনারি ট্রি-এর নোডের গঠন
class Node {
    int data;
    Node left;
    Node right;

    // Constructor
    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class MyBinaryTree {
    Node root;

    // Constructor
    public MyBinaryTree() {
        root = null;
    }

    // 1. In-Order Traversal (Left -> Root -> Right)
    // এটি বাইনারি সার্চ ট্রি-কে সর্টেড অর্ডারে প্রিন্ট করে।
    public void printInOrder(Node node) {
        if (node == null) {
            return;
        }
        // প্রথমে বাম সাব-ট্রি ভিজিট করে
        printInOrder(node.left);
        // তারপর রুটের ডেটা প্রিন্ট করে
        System.out.print(node.data + " ");
        // শেষে ডান সাব-ট্রি ভিজিট করে
        printInOrder(node.right);
    }

    // 2. Pre-Order Traversal (Root -> Left -> Right)
    // এটি ট্রি-কে কপি করতে বা এক্সপ্রেশন ট্রি তৈরি করতে ব্যবহৃত হয়।
    public void printPreOrder(Node node) {
        if (node == null) {
            return;
        }
        // প্রথমে রুটের ডেটা প্রিন্ট করে
        System.out.print(node.data + " ");
        // তারপর বাম সাব-ট্রি ভিজিট করে
        printPreOrder(node.left);
        // শেষে ডান সাব-ট্রি ভিজিট করে
        printPreOrder(node.right);
    }

    // 3. Post-Order Traversal (Left -> Right -> Root)
    // এটি ট্রি ডিলিট করতে ব্যবহৃত হয়।
    public void printPostOrder(Node node) {
        if (node == null) {
            return;
        }
        // প্রথমে বাম সাব-ট্রি ভিজিট করে
        printPostOrder(node.left);
        // তারপর ডান সাব-ট্রি ভিজিট করে
        printPostOrder(node.right);
        // শেষে রুটের ডেটা প্রিন্ট করে
        System.out.print(node.data + " ");
    }

    public static void main(String[] args) {
        MyBinaryTree tree = new MyBinaryTree();

        // ম্যানুয়ালি একটি ট্রি তৈরি করা হলো
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.println("In-Order Traversal:");
        tree.printInOrder(tree.root); // আউটপুট: 4 2 5 1 3
        System.out.println();

        System.out.println("Pre-Order Traversal:");
        tree.printPreOrder(tree.root); // আউটপুট: 1 2 4 5 3
        System.out.println();

        System.out.println("Post-Order Traversal:");
        tree.printPostOrder(tree.root); // আউটপুট: 4 5 2 3 1
        System.out.println();
    }
}