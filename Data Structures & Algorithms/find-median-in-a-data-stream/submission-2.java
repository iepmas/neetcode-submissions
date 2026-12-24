class MedianFinder {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // left
    PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // right

    public MedianFinder() {
    }
    
    public void addNum(int num) {
        if (maxHeap.isEmpty() || num < maxHeap.peek()) {
            maxHeap.add(num);
        } else {
            minHeap.add(num);
        }

        // rebalance:
        int rebalance;
        if (minHeap.size() - maxHeap.size() > 1) {
            rebalance = minHeap.poll();
            maxHeap.add(rebalance);
        } else if (maxHeap.size() - minHeap.size() > 1) {
            rebalance = maxHeap.poll();
            minHeap.add(rebalance);
        }
    }
    
    public double findMedian() {
        int m = maxHeap.size();
        int n = minHeap.size();

        if ((m + n) % 2 == 1) {
            return m > n ? (double) maxHeap.peek() : (double) minHeap.peek();
        } else {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
    }
}
