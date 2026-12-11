class Solution {
    boolean[][] map;
    
    private void dfs(char[][] board, int x, int y) {
        int rows = board.length;
        int cols = board[0].length;

        map[x][y] = true;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1},
        };

        for (int[] d : directions) {
            int dx = x + d[0];
            int dy = y + d[1];

            if (dx < 0 || dx == rows || dy < 0 || dy == cols || map[dx][dy] || board[dx][dy] == 'X') {
                continue;
            }
            dfs(board, dx, dy);
        }
    }

    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        map = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            if (board[r][0] == 'O') {
                map[r][0] = true;
            }

            if (board[r][cols - 1] == 'O') {
                map[r][cols - 1] = true;
            }
        }

        for (int c = 0; c < cols; c++) {
            if (board[0][c] == 'O') {
                map[0][c] = true;
            }

            if (board[rows - 1][c] == 'O') {
                map[rows - 1][c] = true;
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j]) {
                    dfs(board, i, j);
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == false && board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }

    }
}
