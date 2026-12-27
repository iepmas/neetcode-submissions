class TrieNode {
    boolean isWord;
    Map<Character, TrieNode> next;

    TrieNode() { 
        next = new HashMap<>();
    }
}

class Solution {

    TrieNode root = new TrieNode();
    boolean[][] visited;
    List<String> result = new ArrayList<>();

    private void backtrack(char[][] board, int x, int y, TrieNode curr, StringBuilder path) {
        char c = board[x][y];
        TrieNode nextNode = curr.next.get(c);

        if (nextNode == null) {
            return;
        }

        path.append(c);
        visited[x][y] = true;

        if (nextNode.isWord) {
            result.add(path.toString());
            nextNode.isWord = false;
        }

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] d : directions) {
            int dx = x + d[0];
            int dy = y + d[1];

            if (dx < 0 || dy < 0 || dx >= board.length || dy >= board[0].length || visited[dx][dy]) {
                continue;
            }
            backtrack(board, dx, dy, nextNode, path);
        }

        visited[x][y] = false;
        path.deleteCharAt(path.length() - 1);

        if (nextNode.next.isEmpty()) {
            curr.next.remove(c);
        }
    }

    private void addWord(String word) {
        char[] cArr = word.toCharArray();
        TrieNode curr = root;

        for (char c : cArr) {
            if (curr.next.get(c) != null) {
                curr = curr.next.get(c);
                continue;
            }
            TrieNode tmp = new TrieNode();
            curr.next.put(c, tmp);
            curr = tmp;
        }
        curr.isWord = true;
    }

    public List<String> findWords(char[][] board, String[] words) {
        for (String word : words) {
            addWord(word);
        }

        int n = board.length;
        int m = board[0].length;
        visited = new boolean[n][m];

        StringBuilder path = new StringBuilder();
        TrieNode curr = root;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                backtrack(board, i, j, curr, path);
            }
        }
        return result;
    }
}
