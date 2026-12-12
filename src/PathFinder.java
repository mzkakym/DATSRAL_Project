// BFS pathfinding to find shortest path
public class PathFinder {
    private Graph graph;
    private final PlaceStore store;

    public PathFinder(Graph graph, PlaceStore store) {
        this.graph = graph;
        this.store = store;
    }

    public void setGraph(Graph graph) {
        this.graph = graph;
    }

    // Finds the shortest path between two places using BFS.
    public MyList<Place> findPath(Place start, Place end) {
        if (graph == null || start == null || end == null) {
            return null;
        }

        int startIdx = store.indexOf(start.getName());
        int endIdx = store.indexOf(end.getName());

        if (startIdx == -1 || endIdx == -1) {
            return null;
        }

        if (startIdx == endIdx) {
            MyList<Place> single = new MyList<>();
            single.add(start);
            return single;
        }

        int n = store.size();
        boolean[] visited = new boolean[n];
        int[] cameFrom = new int[n];
        for (int i = 0; i < n; i++) {
            cameFrom[i] = -1;
        }

        MyQueue<Integer> queue = new MyQueue<>(n);
        queue.offer(startIdx);
        visited[startIdx] = true;

        boolean found = false;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (current == endIdx) {
                found = true;
                break;
            }

            MyList<Integer> neighbors = graph.getNeighbors(current);
            for (int q = 0; q < neighbors.size(); q++) {
                int neighbor = neighbors.get(q);
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    cameFrom[neighbor] = current;
                    queue.offer(neighbor);
                }
            }
        }

        if (!found) {
            return null;
        }

        return buildPath(cameFrom, startIdx, endIdx);
    }

    // Builds the path from the cameFrom array
    private MyList<Place> buildPath(int[] cameFrom, int startIndex,
                                    int endIndex) {
        MyList<Place> path = new MyList<>();
        int curr = endIndex;

        while (curr != -1) {
            path.add(store.get(curr));
            if (curr == startIndex) {
                break;
            }
            curr = cameFrom[curr];
        }

        path.reverse();
        return path;
    }
}
