class TrieNode {
    boolean isWord;
    Map<Character, TrieNode> next = new HashMap<>();
}

class WordDictionary {
    TrieNode root = new TrieNode();

    public WordDictionary() {
    }

    public void addWord(String word) {
        char[] cArr = word.toCharArray();
        TrieNode curr = root;

        for (char c : cArr) {
            if (curr.next == null) {
                curr.next = new HashMap<Character, TrieNode>();
            }

            if (curr.next.get(c) == null) {
                curr.next.put(c, new TrieNode());
            }
            
            curr = curr.next.get(c);
        }

        curr.isWord = true;
    }

    private boolean find(char[] cArr, int idx, TrieNode curr) {
        if (idx == cArr.length) {
            return curr.isWord ? true : false;
        }

        if (cArr[idx] == '.') {
            boolean containsWord = false;
            for (Map.Entry<Character, TrieNode> entry : curr.next.entrySet()) {
                TrieNode nextNode = entry.getValue();
                containsWord |= find(cArr, idx + 1, nextNode);
                if (containsWord) {
                    return true;
                }
            }
            return containsWord;
        }

        char c = cArr[idx];
        TrieNode nextNode = curr.next.get(c);
        if (nextNode == null) {
            return false;
        }
        return find(cArr, idx + 1, nextNode);
    }

    public boolean search(String word) {
        char[] cArr = word.toCharArray();
        TrieNode curr = root;
        return find(cArr, 0, curr);
    }

}
