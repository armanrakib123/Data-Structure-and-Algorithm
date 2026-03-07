class DisjointSet {

    int[] parent;
    int[] rank;

    // Constructor
    DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];

        // Make Set
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Find with Path Compression
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union by Rank
    void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            }
            else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            }
            else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }

        }
    }
}

public class Main {

    public static void main(String[] args) {

        DisjointSet ds = new DisjointSet(7);

        ds.union(1, 2);
        ds.union(2, 3);
        ds.union(4, 5);

        System.out.println(ds.find(1));
        System.out.println(ds.find(3));
        System.out.println(ds.find(5));

        if (ds.find(1) == ds.find(3)) {
            System.out.println("1 and 3 are in same set");
        }

        if (ds.find(1) != ds.find(5)) {
            System.out.println("1 and 5 are in different set");
        }

    }
}