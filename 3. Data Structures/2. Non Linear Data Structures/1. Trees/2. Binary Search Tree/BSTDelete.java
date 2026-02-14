class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class BSTDelete {


    Node delete(Node root, int key) {
        if (root == null) return null;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {

            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;


            root.data = minValue(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }


    int minValue(Node root) {
        int minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
    }


    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {
        BSTInsert bst = new BSTInsert();
        BSTDelete delTree = new BSTDelete();

        Node root = null;
        int[] values = {5, 3, 7, 2, 4, 6, 8};
        for (int val : values) {
            root = bst.insert(root, val);
        }

        System.out.print("Inorder before delete: ");
        delTree.inorder(root);

        int delKey = 7;
        root = delTree.delete(root, delKey);

        System.out.println("\nDeleted: " + delKey);
        System.out.print("Inorder after delete: ");
        delTree.inorder(root);
    }
}
