class Solution {
    Map<Integer, ArrayList<Integer>> adjacencyList = new HashMap<>();
    boolean result = true;
    Set<Integer> visited = new HashSet<>();

    private void dfs(int node, int parent) {
        if (!result) {
            return;
        }

        if (visited.contains(node)) {
            result = false;
            return;
        }

        visited.add(node);

        for (int neighbor : adjacencyList.getOrDefault(node, new ArrayList<>())) {
            if (neighbor == parent) {
                continue;
            }
            dfs(neighbor, node);
        }
    }

    public boolean validTree(int n, int[][] edges) {
        for (int[] edge : edges) {
            int v1 = edge[0];
            int v2 = edge[1];
            adjacencyList.computeIfAbsent(v1, k -> new ArrayList<>()).add(v2);
            adjacencyList.computeIfAbsent(v2, k -> new ArrayList<>()).add(v1);
        }

        dfs(0, -1);

        return visited.size() == n ? result : false;
    }
}
