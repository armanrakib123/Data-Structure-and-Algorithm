class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class BSTSearch {


    boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;
        if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    public static void main(String[] args) {
        BSTInsert bst = new BSTInsert();
        Node root = null;

        int[] values = {5, 3, 7, 2, 4, 6, 8};
        for (int val : values) {
            root = bst.insert(root, val);
        }

        BSTSearch searchTree = new BSTSearch();
        int key = 6;
        boolean found = searchTree.search(root, key);

        if (found)
            System.out.println("Value " + key + " found in BST.");
        else
            System.out.println("Value " + key + " not found in BST.");
    }
}
