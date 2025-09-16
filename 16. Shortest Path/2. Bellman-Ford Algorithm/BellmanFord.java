import java.util.*;

class BellmanFord {

    static class Edge {
        int source, destination, weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    public static void bellmanFord(List<Edge> edges, int V, int source) {
        int[] distance = new int[V];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;

        // V-1 বার রিল্যাক্সেশন
        for (int i = 1; i < V; i++) {
            for (Edge edge : edges) {
                int u = edge.source;
                int v = edge.destination;
                int w = edge.weight;
                if (distance[u] != Integer.MAX_VALUE && distance[u] + w < distance[v]) {
                    distance[v] = distance[u] + w;
                }
            }
        }

        // নেগেটিভ ওয়েট সাইকেল সনাক্তকরণ
        for (Edge edge : edges) {
            int u = edge.source;
            int v = edge.destination;
            int w = edge.weight;
            if (distance[u] != Integer.MAX_VALUE && distance[u] + w < distance[v]) {
                System.out.println("গ্রাফে একটি নেগেটিভ ওয়েট সাইকেল আছে!");
                return;
            }
        }

        // শর্টেস্ট পাথ প্রিন্ট করা
        System.out.println("নোড থেকে দূরত্ব:");
        for (int i = 0; i < V; i++) {
            System.out.println(i + " -> " + distance[i]);
        }
    }

    public static void main(String[] args) {
        int V = 5; // নোডের সংখ্যা
        int E = 8; // এজের সংখ্যা
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, -1));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 2));
        edges.add(new Edge(1, 4, 2));
        edges.add(new Edge(3, 2, 5));
        edges.add(new Edge(3, 1, 1));
        edges.add(new Edge(4, 3, -3));

        bellmanFord(edges, V, 0); // উৎস নোড 0
    }
}