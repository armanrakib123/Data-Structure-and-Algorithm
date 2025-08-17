import java.util.*;

public class DirectedCycle {
    private int vertices;
    private List<List<Integer>> adjList;

    public DirectedCycle(int vertices) {
        this.vertices = vertices;
        adjList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest) {
        adjList.get(src).add(dest);
    }

    private boolean dfs(int node, boolean[] visited, boolean[] recStack) {
        if (recStack[node]) return true;
        if (visited[node]) return false;

        visited[node] = true;
        recStack[node] = true;

        for (int neighbor : adjList.get(node)) {
            if (dfs(neighbor, visited, recStack)) {
                return true;
            }
        }

        recStack[node] = false;
        return false;
    }

    public boolean hasCycle() {
        boolean[] visited = new boolean[vertices];
        boolean[] recStack = new boolean[vertices];

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (dfs(i, visited, recStack)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        DirectedCycle g = new DirectedCycle(4);
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(2, 3);

        System.out.println("Directed Graph has cycle? " + g.hasCycle());
    }
}
