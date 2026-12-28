class Solution {
    // mst problem?
    record Edge(int target, int weight) {}
    
    Map<Integer, List<Edge>> adjList = new HashMap<>();
    int maxTime = -1;

    public int networkDelayTime(int[][] times, int n, int k) {
        for (int[] time : times) {
            int source = time[0];
            int target = time[1];
            int weight = time[2];

            adjList.computeIfAbsent(source, x -> new ArrayList<>()).add(new Edge(target, weight));
        }

        PriorityQueue<Edge> minHeap = new PriorityQueue<>(Comparator.comparingInt(Edge::weight));
        Set<Integer> visited = new HashSet<>();
        minHeap.offer(new Edge(k, 0));

        while (!minHeap.isEmpty()) {
            Edge current = minHeap.poll();
            if (visited.contains(current.target)) {
                continue;
            }

            visited.add(current.target);
            maxTime = current.weight;
            if (visited.size() == n) {
                return maxTime;
            }

            for (Edge e : adjList.getOrDefault(current.target, new ArrayList<>())) {
                Edge updated = new Edge(e.target, e.weight + current.weight);
                minHeap.offer(updated);
            }
        }

        return visited.size() < n ? -1 : maxTime;
    }
}
