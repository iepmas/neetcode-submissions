class Solution {
    PriorityQueue<Integer> pq;

    public int findKthLargest(int[] nums, int k) {
        pq = new PriorityQueue<>(k + 1);

        for (int num : nums) {
            pq.add(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek();
        
    }
}
