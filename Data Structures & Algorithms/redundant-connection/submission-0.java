class Solution {
    Map<Integer, List<Integer>> adjacencyList = new HashMap<>();
    Set<Integer> visited = new HashSet<>();
    Set<Integer> result = new HashSet<>(); // store the cycle. store edge or vertices? idk.
    boolean cycleDone = false; // indicator for state of cycle construction
    boolean cycleDetected = false; // indicator for cycle detection
    int cycleRoot = -1;

    private void dfs(int node, int parent) {
        System.out.println(parent + " to " + node);

        if (visited.contains(node)) {
            // cycle detected!.
            cycleDetected = true;
            cycleRoot = node;
            result.add(node);
            return;
        }

        visited.add(node);

        List<Integer> neighbors = adjacencyList.getOrDefault(node, new ArrayList<>());
        for (int i = 0; i < neighbors.size(); i++) {
            int neighbor = neighbors.get(i);
            if (neighbor == parent || cycleDetected) {
                continue;
            }
            dfs(neighbor, node);
        }

        if (cycleDone) {
            System.out.println("Done CYCLE!");
            return;
        }

        if (cycleDetected) {
            System.out.println("Cycle Detected!");
            if (node != cycleRoot) {
                result.add(node);
                return;
            }

            if (node == cycleRoot) {
                cycleDone = true;
                return;
            }
        }


    }

    public int[] findRedundantConnection(int[][] edges) {
        for (int[] edge : edges) {
            int v0 = edge[0];
            int v1 = edge[1];

            adjacencyList.computeIfAbsent(v0, k -> new ArrayList<>()).add(v1);
            adjacencyList.computeIfAbsent(v1, k -> new ArrayList<>()).add(v0);
        }

        dfs(1, 0);

        System.out.println(result);

        for (int i = edges.length - 1; i >= 0; i--) {
            int[] edge = edges[i];
            int v0 = edge[0];
            int v1 = edge[1];

            if (result.contains(v0) && result.contains(v1)) {
                return edge;
            }
        }
        return new int[2];

    }
}
