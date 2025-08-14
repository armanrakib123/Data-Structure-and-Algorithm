import java.util.*;

public class DirectedGraph {
    private List<List<Integer>> adjList;

    public DirectedGraph(int vertices) {
        adjList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest) {
        adjList.get(src).add(dest);
    }

    public void printGraph() {
        for (int i = 0; i < adjList.size(); i++) {
            System.out.print(i + " → ");
            for (Integer node : adjList.get(i)) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        DirectedGraph g = new DirectedGraph(3);
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.printGraph();
    }
}