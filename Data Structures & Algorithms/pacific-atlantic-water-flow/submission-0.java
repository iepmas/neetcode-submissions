class Solution {
    List<List<Integer>> result = new ArrayList<>();
    boolean[][] pacific;
    boolean[][] atlantic;

    private void dfs(int[][] map, int x, int y, boolean[][] visited) {
        int rows = map.length;
        int cols = map[0].length;

        visited[x][y] = true;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1},
        };

        for (int[] d : directions) {
            int dx = x + d[0];
            int dy = y + d[1];

            if (dx < 0 || dy < 0 || dx == rows || dy == cols || visited[dx][dy] || map[dx][dy] < map[x][y]) {
                continue;
            }
            dfs(map, dx, dy, visited);
        }
    }
    
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        
        pacific  = new boolean[rows][cols];
        atlantic = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            pacific[r][0]         = true;
            atlantic[r][cols - 1] = true;
        }

        for (int c = 0; c < cols; c++) {
            pacific[0][c]         = true;
            atlantic[rows - 1][c] = true;
        }


        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c]) {
                    dfs(heights, r, c, pacific);
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (atlantic[r][c]) {
                    dfs(heights, r, c, atlantic);
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    List<Integer> entry = new ArrayList<>();
                    entry.add(r);
                    entry.add(c);
                    result.add(entry);
                }
            }
        }

        return result;
    }
}
