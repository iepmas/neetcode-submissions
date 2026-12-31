public record GridEntry(int height, int r, int c) {}

class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<GridEntry> minHeap = new PriorityQueue<>(Comparator.comparingInt(GridEntry::height));

        minHeap.offer(new GridEntry(grid[0][0], 0, 0));
        visited[0][0] = true;
        int t = 0;
        while (!minHeap.isEmpty()) {

            GridEntry curr = minHeap.poll();
            int x = curr.r;
            int y = curr.c;
            int height = curr.height;

            t = Math.max(t, height);
            
            if (x == n - 1 && y == n - 1) {
                break;
            }


            // add neighbors?
            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            for (int[] d : directions) { 
                int dx = x + d[0];
                int dy = y + d[1];

                if (dx >= 0 && dx < n && dy >= 0 && dy < n && !visited[dx][dy]) {
                    visited[dx][dy] = true;
                    minHeap.offer(new GridEntry(grid[dx][dy], dx, dy));
                }
            }
        }
        return t;
    }
}
