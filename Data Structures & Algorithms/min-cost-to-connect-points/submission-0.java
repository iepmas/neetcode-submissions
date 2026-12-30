class Solution {
    private int manDistance(int[] p1, int[] p2) {
        int x = Math.abs(p1[0] - p2[0]);
        int y = Math.abs(p1[1] - p2[1]);
        
        return x + y;
    }

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;

        boolean[] visited = new boolean[n];
        int[] minDistance = new int[n];
        Arrays.fill(minDistance, Integer.MAX_VALUE);

        minDistance[0] = 0;
        int totalCost = 0;

        for (int i = 0; i < n; i++) {
            
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || minDistance[j] < minDistance[u])) {
                    u = j;
                }
            }

            visited[u] = true;
            totalCost += minDistance[u];

            // update the minDistance array w/ this new knowledge
            for (int v = 0; v < n; v++) {
                if (!visited[v] && manDistance(points[u], points[v]) < minDistance[v]) {
                    minDistance[v] = manDistance(points[u], points[v]);
                }
            }
        }
        return totalCost;
    }
}
