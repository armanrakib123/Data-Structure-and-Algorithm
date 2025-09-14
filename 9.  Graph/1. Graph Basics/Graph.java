import java.util.*;

public class Graph {
    private Map<Integer, List<Integer>> adjacencyList;

    // Constructor
    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    // গ্রাফে নতুন ভার্টেক্স যোগ করা
    public void addVertex(int vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }

    // গ্রাফে নতুন এজ যোগ করা (আনডিরেক্টেড)
    public void addEdge(int vertex1, int vertex2) {
        // vertex1 থেকে vertex2
        adjacencyList.get(vertex1).add(vertex2);
        // vertex2 থেকে vertex1 (কারণ এটি আনডিরেক্টেড)
        adjacencyList.get(vertex2).add(vertex1);
    }

    // Breadth-First Search (BFS) Traversal
    public void bfs(int startVertex) {
        System.out.print("BFS Traversal: ");
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            int currentVertex = queue.poll();
            System.out.print(currentVertex + " ");

            for (int neighbor : adjacencyList.get(currentVertex)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Depth-First Search (DFS) Traversal
    public void dfs(int startVertex) {
        System.out.print("DFS Traversal: ");
        Set<Integer> visited = new HashSet<>();
        dfsRecursive(startVertex, visited);
        System.out.println();
    }

    // DFS এর জন্য রিকার্সিভ হেল্পার ফাংশন
    private void dfsRecursive(int currentVertex, Set<Integer> visited) {
        visited.add(currentVertex);
        System.out.print(currentVertex + " ");

        for (int neighbor : adjacencyList.get(currentVertex)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph();

        // ভার্টেক্স যোগ করা হচ্ছে
        graph.addVertex(0);
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);

        // এজ যোগ করা হচ্ছে
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        // BFS এবং DFS ট্রাভার্সাল চালানো হচ্ছে
        graph.bfs(0); // আউটপুট হতে পারে: BFS Traversal: 0 1 2 3 4
        graph.dfs(0); // আউটপুট হতে পারে: DFS Traversal: 0 1 2 3 4
    }
}