class Disjoint_Set {

    int[] parent;

    // constructor
    Disjoint_Set(int n) {
        parent = new int[n];

        // initially every element is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    // find root
    int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        // path compression
        return parent[x] = find(parent[x]);
    }

    // union
    void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }
}

public class DisjointSet{

    public static void main(String[] args) {

        Disjoint_Set ds = new Disjoint_Set(6);

        ds.union(0, 1);
        ds.union(1, 2);
        ds.union(3, 4);

        System.out.println("Parent of 2: " + ds.find(2));
        System.out.println("Parent of 4: " + ds.find(4));

        if (ds.find(0) == ds.find(2)) {
            System.out.println("0 and 2 are connected");
        }

        if (ds.find(0) != ds.find(4)) {
            System.out.println("0 and 4 are not connected");
        }
    }
}
