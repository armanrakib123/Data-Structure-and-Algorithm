class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class BSTInsert {

    Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }
        if (val < root.data)
            root.left = insert(root.left, val);
        else
            root.right = insert(root.right, val);
        return root;
    }


    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {
        BSTInsert tree = new BSTInsert();
        Node root = null;

        int[] values = {5, 3, 7, 2, 4, 6, 8};
        for (int val : values) {
            root = tree.insert(root, val);
        }

        System.out.print("Inorder after insertion: ");
        tree.inorder(root);
    }
}
