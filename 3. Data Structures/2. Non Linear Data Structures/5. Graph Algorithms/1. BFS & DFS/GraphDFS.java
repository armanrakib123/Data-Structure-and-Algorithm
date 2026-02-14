import java.util.*;

class GraphDFS {
    private int V; // Number of vertices
    private LinkedList<Integer>[] adj; // Adjacency List

    GraphDFS(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i) {
            adj[i] = new LinkedList<>();
        }
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    // Recursive helper for DFS
    void DFSRecursive(int v, boolean[] visited) {
        // Mark the current node as visited and print it
        visited[v] = true;
        System.out.print(v + " ");

        // Recur for all the vertices adjacent to this vertex
        for (int n : adj[v]) {
            if (!visited[n]) {
                DFSRecursive(n, visited);
            }
        }
    }

    // DFS traversal from a given source v
    void DFS(int v) {
        boolean[] visited = new boolean[V];
        System.out.print("DFS Traversal: ");
        DFSRecursive(v, visited);
        System.out.println();
    }
}