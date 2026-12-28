class Solution {
    Map<String, PriorityQueue<String>> adjList = new HashMap<>();
    List<String> result = new ArrayList<>();
    
    public List<String> findItinerary(List<List<String>> tickets) {
        for (List<String> ticket : tickets) {
            String u = ticket.get(0);
            String v = ticket.get(1);

            adjList.computeIfAbsent(u, k -> new PriorityQueue<>()).offer(v);
        }

        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");

        while (!stack.isEmpty()) {
            String u = stack.peek();
            PriorityQueue<String> edges = adjList.get(u);

            if (edges != null && !edges.isEmpty()) {
                stack.push(edges.poll());
            } else {
                result.add(stack.pop());
            }
        }
        Collections.reverse(result);
        return result;    
    }
}
