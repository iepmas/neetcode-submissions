class Solution {
    Map <String, List<String>> adjacencyList = new HashMap<>();
    int result = 0;
    Queue<String> q = new LinkedList<>();
    Set<String> visited = new HashSet<>();
    boolean foundPath = false;

    private void bfs(String word, String target) {
        visited.add(word);

        q.add(word);
        while(!q.isEmpty()) {
            
            if (foundPath) {
                break;
            }

            int levelSize = q.size();
            result++;
            for (int i = 0; i < levelSize; i++) {

                String currWord = q.poll();

                if (currWord.equals(target)) {
                    System.out.println("HERE: " + currWord);
                    foundPath = true;
                    break;
                }

                // generate patterns:
                for (int j = 0; j < currWord.length(); j++) {
                    StringBuilder sb = new StringBuilder(currWord);
                    sb.setCharAt(j, '*');
                    String pattern = sb.toString();

                    // add neighboring words of the patterns to q.
                    List<String> neighbors = adjacencyList.getOrDefault(pattern, new ArrayList<>());
                    for (String neighbor : neighbors) {
                        if (visited.contains(neighbor)) {
                            continue;
                        }

                        q.add(neighbor);
                        visited.add(neighbor);
                    }
                }
            }
        }
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // wordList.add(beginWord);
        for (String word : wordList) {
            for (int i = 0; i < word.length(); i++) {
                StringBuilder sb = new StringBuilder(word);
                sb.setCharAt(i, '*');
                String pattern = sb.toString();
                adjacencyList.computeIfAbsent(pattern, k -> new ArrayList<>()).add(word);
            }
        }

        bfs(beginWord, endWord);

        return foundPath ? result : 0;
    }
}



// for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
//     System.out.println(entry.getKey() + ": ");
//     for (String s : entry.getValue()) {
//         System.out.println("    " + s);
//     }
// }