import java.util.*;

class KruskalMST {

    static class Edge implements Comparable<Edge> {
        int source, destination, weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return this.weight - other.weight;
        }
    }

    static class DisjointSet {
        int[] parent;

        public DisjointSet(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int i) {
            if (parent[i] == i)
                return i;
            return parent[i] = find(parent[i]);
        }

        public void union(int i, int j) {
            int root_i = find(i);
            int root_j = find(j);
            if (root_i != root_j) {
                parent[root_i] = root_j;
            }
        }
    }

    public static void kruskalMST(List<Edge> edges, int V) {
        // এজগুলোকে ওজনের ভিত্তিতে সাজানো
        Collections.sort(edges);

        DisjointSet ds = new DisjointSet(V);
        List<Edge> resultMST = new ArrayList<>();
        int edgeCount = 0;
        int totalWeight = 0;

        for (Edge edge : edges) {
            if (edgeCount >= V - 1)
                break;

            if (ds.find(edge.source) != ds.find(edge.destination)) {
                ds.union(edge.source, edge.destination);
                resultMST.add(edge);
                totalWeight += edge.weight;
                edgeCount++;
            }
        }

        System.out.println("মিনিমাম স্প্যানিং ট্রি এর এজ:");
        for (Edge edge : resultMST) {
            System.out.println(edge.source + " - " + edge.destination + " | ওজন: " + edge.weight);
        }
        System.out.println("মোট ওজন: " + totalWeight);
    }

    public static void main(String[] args) {
        int V = 4;
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        kruskalMST(edges, V);
    }
}