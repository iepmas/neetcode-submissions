class Solution {
    Map<Integer, ArrayList<Integer>> edges = new HashMap<>();
    int[] result;
    int index = 0;
    Set<Integer> visited = new HashSet<>();
    Set<Integer> finishedProcessing = new HashSet<>();
    boolean possible = true;

    private void dfs(int node) {
        if (!possible) {
            return;
        }

        if (edges.get(node) == null || edges.get(node).size() == 0) {
            if (!finishedProcessing.contains(node)) {
                finishedProcessing.add(node);
                result[index] = node;
                index++;
            }
            return;
        }

        if (visited.contains(node)) {
            // loop detected 
            possible = false;
            return;
        }

        visited.add(node);

        List<Integer> neighbors = edges.get(node);
        int n = neighbors.size();
        for (int i = 0; i < n; i++) {
            dfs(neighbors.get(i));
        }
        finishedProcessing.add(node);
        edges.put(node, new ArrayList<>());
        result[index] = node;
        index++;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        result = new int[numCourses];

        for (int[] i : prerequisites) {
            int edge = i[0];
            int neighbor = i[1];
            edges.computeIfAbsent(edge, k -> new ArrayList<>()).add(neighbor);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!visited.contains(i)) {
                dfs(i);
            }
        }
        
        return possible ? result : new int [0];
    }
}
