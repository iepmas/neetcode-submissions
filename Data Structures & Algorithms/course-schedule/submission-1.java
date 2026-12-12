class Solution {
    Map<Integer, List<Integer>> edges = new HashMap<>();
    Set<Integer> visited = new HashSet<>();
    boolean result = false;

    private void debug() {
        for (Map.Entry<Integer, List<Integer>> entry : edges.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    private void dfs(int node) {
        // check if this has been visited...
        if (result || !edges.containsKey(node) || edges.get(node).isEmpty()) {
            return;
        }

        // check if its been visited. cause then we have a loop...
        if (visited.contains(node)) {
            result = true;
            return;
        }

        visited.add(node);

        List<Integer> neighborNodes = edges.get(node);
        int n = neighborNodes.size();
        for (int neighbor : neighborNodes) {
            dfs(neighbor);
            // neighborNodes.remove(neighbor);
            // edges.put(node, neighborNodes);
        }
        edges.put(node, new ArrayList<>());
        
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // construct adjacency list
        for (int[] prereq : prerequisites) {
            edges.computeIfAbsent(prereq[1], k -> new ArrayList<>()).add(prereq[0]);
            // edges.put(prereq[1], edges.getOrDefault(prereq[1], new ArrayList<>()).add(prereq[0]));
        }
        
        debug();

        for (Map.Entry<Integer, List<Integer>> entry : edges.entrySet()) {
            if (result) {
                break;
            }
            dfs(entry.getKey());
        }

        return !result;

    }
}
