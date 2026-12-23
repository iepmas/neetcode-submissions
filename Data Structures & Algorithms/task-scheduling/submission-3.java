public record Pair(int task, int cooldown){}

class Solution {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    Map<Character, Integer> freqMap = new HashMap<>();
    Queue<Pair> cooldownQueue = new ArrayDeque<>();

    public int leastInterval(char[] tasks, int n) {
        for (char task : tasks) {
            freqMap.put(task, freqMap.getOrDefault(task, 0) + 1);
        }

        maxHeap.addAll(freqMap.values());

        int time = 0;

        while (maxHeap.size() != 0 || !cooldownQueue.isEmpty()) {
            time++;

            
            if (!maxHeap.isEmpty()) {
                int remaining = maxHeap.poll() - 1;
                if (remaining > 0) {
                    cooldownQueue.add(new Pair(remaining, time + n));
                }
            }

            if (!cooldownQueue.isEmpty() && cooldownQueue.peek().cooldown() == time) {
                maxHeap.add(cooldownQueue.poll().task());
            }
        }
        return time;

    }
}
