import java.util.*;

public class DijkstraAlgorithm {

    // একটি ক্লাস যা গ্রাফের প্রান্তের প্রতিনিধিত্ব করে
    static class Edge {
        int targetNode;
        int weight;

        public Edge(int targetNode, int weight) {
            this.targetNode = targetNode;
            this.weight = weight;
        }
    }

    // একটি ক্লাস যা PriorityQueue তে নোডগুলির দূরত্ব ট্র্যাক করে
    static class Node implements Comparable<Node> {
        int vertex;
        int distance;

        public Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        // PriorityQueue কে সর্বনিম্ন দূরত্ব অনুযায়ী সর্ট করার জন্য
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    // ডাইকস্ট্রার অ্যালগরিদম বাস্তবায়ন
    public int[] dijkstra(int numNodes, List<List<Edge>> graph, int source) {
        // dist[i] উৎসের নোড থেকে i নোডের সর্বনিম্ন দূরত্ব সংরক্ষণ করবে
        int[] dist = new int[numNodes];
        // dist অ্যারে কে infinity দিয়ে ইনিশিয়ালাইজ করুন
        Arrays.fill(dist, Integer.MAX_VALUE);

        // উৎসের নোডের দূরত্ব 0 সেট করুন
        dist[source] = 0;

        // PriorityQueue যা সর্বনিম্ন দূরত্বের নোডগুলিকে অগ্রাধিকার দেবে
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0)); // উৎস নোড যোগ করুন

        while (!pq.isEmpty()) {
            Node currentNode = pq.poll(); // সর্বনিম্ন দূরত্বের নোডটি বের করুন
            int u = currentNode.vertex;
            int currentDistance = currentNode.distance;

            // যদি বর্তমান দূরত্ব dist[u] এর চেয়ে বেশি হয়, তাহলে এটি একটি পুরানো/অপ্রয়োজনীয় এন্ট্রি
            if (currentDistance > dist[u]) {
                continue;
            }

            // u নোডের প্রতিটি প্রতিবেশীর জন্য
            for (Edge edge : graph.get(u)) {
                int v = edge.targetNode;
                int weight = edge.weight;

                // যদি u এর মাধ্যমে v তে যাওয়া বর্তমান সর্বনিম্ন dist[v] এর চেয়ে কম হয়
                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight; // dist[v] আপডেট করুন
                    pq.add(new Node(v, dist[v])); // PriorityQueue তে যোগ করুন
                }
            }
        }

        return dist; // উৎসের নোড থেকে প্রতিটি নোডের সর্বনিম্ন দূরত্ব ফেরত দিন
    }

    public static void main(String[] args) {
        int numNodes = 5; // মোট নোডের সংখ্যা (0 থেকে 4)
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < numNodes; i++) {
            graph.add(new ArrayList<>());
        }

        // গ্রাফ তৈরি করা (উদাহরণ থেকে)
        graph.get(0).add(new Edge(1, 4)); // A -> B (4)
        graph.get(0).add(new Edge(2, 2)); // A -> C (2)
        graph.get(1).add(new Edge(4, 3)); // B -> E (3)
        graph.get(2).add(new Edge(1, 1)); // C -> B (1)
        graph.get(2).add(new Edge(3, 5)); // C -> D (5)
        graph.get(3).add(new Edge(4, 1)); // D -> E (1)

        int sourceNode = 0; // A কে উৎস নোড হিসাবে ধরা হয়েছে (0-ইনডেক্সড)
        DijkstraAlgorithm dijkstra = new DijkstraAlgorithm();
        int[] shortestDistances = dijkstra.dijkstra(numNodes, graph, sourceNode);

        System.out.println("Shortest distances from source node " + sourceNode + ":");
        for (int i = 0; i < numNodes; i++) {
            System.out.println("Node " + i + ": " + shortestDistances[i]);
        }
        /*
        Output (Node 0 = A, 1 = B, 2 = C, 3 = D, 4 = E):
        Shortest distances from source node 0:
        Node 0: 0
        Node 1: 3
        Node 2: 2
        Node 3: 7
        Node 4: 6
        */
    }
}