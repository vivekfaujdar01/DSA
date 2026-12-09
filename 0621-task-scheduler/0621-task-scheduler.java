class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        // Count task frequencies
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Max Heap for available tasks
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int count : freq) {
            if (count > 0) {
                maxHeap.offer(count);
            }
        }

        Queue<int[]> cooldown = new ArrayDeque<>(); // [remaining frequency, ready time]
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {

            time++;

            // Release tasks whose cooldown has finished
            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                int[] task = cooldown.poll();
                maxHeap.offer(task[0]);
            }

            // Execute the most frequent available task
            if (!maxHeap.isEmpty()) {

                int count = maxHeap.poll();
                count--;

                // Put unfinished task into cooldown
                if (count > 0) {
                    cooldown.offer(
                        new int[]{count, time + n + 1}
                    );
                }
            }
        }

        return time;
    }
}