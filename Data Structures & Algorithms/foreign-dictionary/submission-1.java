class Solution {
    Map<Character, List<Character>> adj = new HashMap<>();
    Set<Character> visiting = new HashSet<>();
    Set<Character> visited = new HashSet<>();
    boolean possible = true;
    StringBuilder sb = new StringBuilder();


    private void topologicalSort(Character c) {
        if (!possible || visited.contains(c)) {
            return;
        }

        if (visiting.contains(c)) {
            possible = false;
            return;
        }

        visiting.add(c);

        List<Character> neighbors = adj.getOrDefault(c, new ArrayList<>());
        for (char next : neighbors) {
            topologicalSort(next);
        }

        visiting.remove(c);
        visited.add(c);
        sb.append(c);

        adj.put(c, new ArrayList<>());
    }

    public String foreignDictionary(String[] words) {
        // 1. register all chars
        for (String word : words) {
            for (char c : word.toCharArray()) {
                adj.computeIfAbsent(c, k -> new ArrayList<>());
            }
        }

        // check if dag?
        int n = words.length;
        for (int i = 1; i < n; i++) {
            String prevWord = words[i - 1];
            String word = words[i];

            if (prevWord.length() > word.length() && prevWord.startsWith(word)) {
                return "";
            }
            
            for (int j = 0; j < Math.min(prevWord.length(), word.length()); j++) {
                if (prevWord.charAt(j) != word.charAt(j)) {
                    adj.get(prevWord.charAt(j)).add(word.charAt(j));
                    break;
                }
            }
        }

        for (char key : adj.keySet()) {
            if (!visited.contains(key)) {
                topologicalSort(key);
            }
        }

        return possible ? sb.reverse().toString() : "";
    }
}
