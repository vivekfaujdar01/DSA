// Idle Interval Skipping
class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int count : freq) {
            if (count > 0) {
                maxHeap.offer(count);
            }
        }

        Queue<int[]> cooldown = new ArrayDeque<>();
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {

            time++;

            // Optimization: skip unnecessary idle intervals
            if (maxHeap.isEmpty() && !cooldown.isEmpty()) {
                time = Math.max(time, cooldown.peek()[1]);
            }

            // Release cooled tasks
            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                maxHeap.offer(cooldown.poll()[0]);
            }

            // Execute the most frequent available task
            if (!maxHeap.isEmpty()) {

                int count = maxHeap.poll() - 1;

                if (count > 0) {
                    cooldown.offer(new int[] { count, time + n + 1 });
                }
            }
        }

        return time;
    }
}