class Node {
    boolean end;
    Map<Character, Node> next;

    Node () {
        this.end = false;
        next = new HashMap<>();
    }
}

class PrefixTree {
    Node root = new Node();

    public PrefixTree() {     
    }

    public void insert(String word) {
        char[] cArray = word.toCharArray();
        Node curr = root;
        for (char c : cArray) {
            if (curr.next.get(c) != null) {
                curr = curr.next.get(c);
            } else {
                Node tmp = new Node();
                curr.next.put(c, tmp);
                curr = tmp;
            }
        }
        curr.end = true;
    }

    public boolean search(String word) {
        char[] cArr = word.toCharArray();
        Node curr = root;
        for (char c : cArr) {
            if (curr.next.get(c) == null) {
                return false;
            }
            curr = curr.next.get(c);
        }
        
        return curr.end ? true : false;
    }

    public boolean startsWith(String prefix) {
        char[] cArr = prefix.toCharArray();
        Node curr = root;
        for (char c : cArr) {
            if (curr.next.get(c) == null) {
                return false;
            }
            curr = curr.next.get(c);
        }
        
        return curr.next.size() > 0 || curr.end ? true : false;   
    }
}
