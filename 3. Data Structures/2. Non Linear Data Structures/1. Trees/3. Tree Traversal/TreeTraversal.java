class Node {
    char data;
    Node left, right;

    Node(char val) {
        data = val;
        left = right = null;
    }
}

public class TreeTraversal {

    // Inorder
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Preorder
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static void main(String[] args) {
        TreeTraversal tree = new TreeTraversal();

        // Constructing the example tree
        Node root = new Node('A');
        root.left = new Node('B');
        root.right = new Node('C');
        root.left.left = new Node('D');
        root.left.right = new Node('E');
        root.right.right = new Node('F');

        System.out.print("Inorder: ");
        tree.inorder(root);   // Output: D B E A C F
        System.out.println();

        System.out.print("Preorder: ");
        tree.preorder(root);  // Output: A B D E C F
        System.out.println();

        System.out.print("Postorder: ");
        tree.postorder(root); // Output: D E B F C A
    }
}
