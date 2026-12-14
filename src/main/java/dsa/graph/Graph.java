package dsa.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/** Weighted graph using adjacency lists (vertices 0..n-1). */
public class Graph {
    private record Edge(int to, int weight) {}

    private final int n;
    private final boolean directed;
    private final List<List<Edge>> adj = new ArrayList<>();

    public Graph(int n, boolean directed) {
        this.n = n;
        this.directed = directed;
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v) { addEdge(u, v, 1); }

    public void addEdge(int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        if (!directed) adj.get(v).add(new Edge(u, w));
    }

    /** BFS order from src. O(V + E). Also gives shortest path in an unweighted graph. */
    public List<Integer> bfs(int src) {
        List<Integer> order = new ArrayList<>();
        boolean[] seen = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        q.add(src);
        seen[src] = true;
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (Edge e : adj.get(u)) {
                if (!seen[e.to]) { seen[e.to] = true; q.add(e.to); }
            }
        }
        return order;
    }

    /** DFS order from src (recursive). O(V + E). */
    public List<Integer> dfs(int src) {
        List<Integer> order = new ArrayList<>();
        dfs(src, new boolean[n], order);
        return order;
    }

    private void dfs(int u, boolean[] seen, List<Integer> order) {
        seen[u] = true;
        order.add(u);
        for (Edge e : adj.get(u)) if (!seen[e.to]) dfs(e.to, seen, order);
    }

    /** Dijkstra shortest distances from src (non-negative weights). O((V + E) log V). */
    public int[] dijkstra(int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[] {src, 0});
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int u = top[0], d = top[1];
            if (d > dist[u]) continue; // stale entry
            for (Edge e : adj.get(u)) {
                int nd = d + e.weight;
                if (nd < dist[e.to]) {
                    dist[e.to] = nd;
                    pq.add(new int[] {e.to, nd});
                }
            }
        }
        return dist;
    }

    /** Topological order via Kahn's algorithm (directed graphs). Empty list if a cycle exists. */
    public List<Integer> topologicalSort() {
        int[] indeg = new int[n];
        for (List<Edge> list : adj) for (Edge e : list) indeg[e.to]++;
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (Edge e : adj.get(u)) if (--indeg[e.to] == 0) q.add(e.to);
        }
        return order.size() == n ? order : new ArrayList<>();
    }
}
