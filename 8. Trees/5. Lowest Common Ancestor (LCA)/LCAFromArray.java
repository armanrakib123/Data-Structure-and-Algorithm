import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class LCAFromArray {

    // Build Binary Tree from Array (Level Order)
    public Node buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        Node root = new Node(arr[0]);
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int i = 1;
        while (!q.isEmpty() && i < arr.length) {
            Node current = q.poll();

            // Left child
            if (arr[i] != null) {
                current.left = new Node(arr[i]);
                q.add(current.left);
            }
            i++;

            if (i >= arr.length) break;

            // Right child
            if (arr[i] != null) {
                current.right = new Node(arr[i]);
                q.add(current.right);
            }
            i++;
        }

        return root;
    }

    // Lowest Common Ancestor in Binary Tree
    public Node findLCA(Node root, int n1, int n2) {
        if (root == null) return null;
        if (root.data == n1 || root.data == n2)
            return root;

        Node left = findLCA(root.left, n1, n2);
        Node right = findLCA(root.right, n1, n2);

        if (left != null && right != null)
            return root;

        return (left != null) ? left : right;
    }

    public static void main(String[] args) {
        LCAFromArray treeOps = new LCAFromArray();

        // Tree represented as array (null = no child)
        Integer[] arr = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};
        Node root = treeOps.buildTree(arr);

        int n1 = 6;
        int n2 = 4;

        Node lca = treeOps.findLCA(root, n1, n2);
        if (lca != null)
            System.out.println("LCA of " + n1 + " and " + n2 + " is: " + lca.data);
        else
            System.out.println("LCA not found.");
    }
}
