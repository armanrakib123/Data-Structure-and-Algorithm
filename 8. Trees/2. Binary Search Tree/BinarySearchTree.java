class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}


public class BinarySearchTree {

    Node root;


    Node insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (val < root.data)
            root.left = insert(root.left, val);
        else
            root.right = insert(root.right, val);
        return root;
    }


    boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;
        if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }


    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }


    int minValue(Node root) {
        int minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
    }


    Node delete(Node root, int key) {
        if (root == null) return null;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            // Node with only one child or no child
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;


            root.data = minValue(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }


    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();

        int[] values = {8, 3, 10, 1, 6, 14, 4, 7, 13};

        for (int val : values) {
            tree.root = tree.insert(tree.root, val);
        }

        System.out.print("Inorder Traversal: ");
        tree.inorder(tree.root);
        System.out.println();

        int searchKey = 6;
        System.out.println("Search " + searchKey + ": " + tree.search(tree.root, searchKey));

        int deleteKey = 10;
        System.out.println("Deleting " + deleteKey);
        tree.root = tree.delete(tree.root, deleteKey);

        System.out.print("Inorder After Deletion: ");
        tree.inorder(tree.root);
    }
}
