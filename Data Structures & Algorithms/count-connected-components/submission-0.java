class Solution {
    // prim or kadahn?
    Map<Integer, List<Integer>> adjList = new HashMap<>();
    Set<Integer> visited = new HashSet<>();
    int numOfComponents = 0;

    private void dfs(int node, int parent) {

        if (visited.contains(node)) {
            return;
        }

        visited.add(node);

        List<Integer> neighbors = adjList.getOrDefault(node, new ArrayList<>());
        int n = neighbors.size();
        for (int i = 0; i < n; i++) {
            if (neighbors.get(i) == parent) {
                continue;
            }
            dfs(neighbors.get(i), node);
        }

    }

    public int countComponents(int n, int[][] edges) {
        for (int[] edge : edges) {
            int v1 = edge[0];
            int v2 = edge[1];

            adjList.computeIfAbsent(v1, k -> new ArrayList<>()).add(v2);
            adjList.computeIfAbsent(v2, k -> new ArrayList<>()).add(v1);
        }

        for (int i = 0; i < n; i++) {
            if (!visited.contains(i)) {
                dfs(i, -1);
                numOfComponents++;
            }
        }

        return numOfComponents;
    }
}
