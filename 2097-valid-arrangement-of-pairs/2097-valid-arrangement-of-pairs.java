class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Queue<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build directed graph
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new LinkedList<>()).offer(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting vertex
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.getOrDefault(node, 0) -
                in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path using DFS
        List<Integer> path = new ArrayList<>();
        dfs(start, graph, path);

        // Reverse the path
        Collections.reverse(path);

        // Convert vertices into edges
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node,
                     Map<Integer, Queue<Integer>> graph,
                     List<Integer> path) {

        Queue<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.poll();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
