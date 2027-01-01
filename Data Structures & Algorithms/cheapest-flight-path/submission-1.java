record FlightInfo(int dest, int price) {}
record State(int city, int cost, int stops) {}

class Solution {
    Map<Integer, List<FlightInfo>> edges = new HashMap<>();


    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // build adjacency list
        for (int[] flight : flights) {
            int source = flight[0];
            int dest = flight[1];
            int price = flight[2];
            edges.computeIfAbsent(source, x -> new ArrayList<>()).add(new FlightInfo(dest, price));
        }

        // run dijkstra's algorithm
        int[] minStops = new int[n];
        Arrays.fill(minStops, Integer.MAX_VALUE);

        PriorityQueue<State> minHeap = new PriorityQueue<>(Comparator.comparingInt(State::cost));
        minHeap.offer(new State(src, 0, 0));

        while (!minHeap.isEmpty()) {
            State state = minHeap.poll();
            int city = state.city();
            int cost = state.cost();
            int stops = state.stops();
            
            if (city == dst) {
                return cost;
            }

            if (stops > k || stops >= minStops[city]) {
                continue;
            }

            minStops[city] = stops;

            for (FlightInfo flight : edges.getOrDefault(city, new ArrayList<>())) {
                minHeap.offer(new State(flight.dest, cost + flight.price(), stops + 1));
            }
        }
        return -1;
    }
}
