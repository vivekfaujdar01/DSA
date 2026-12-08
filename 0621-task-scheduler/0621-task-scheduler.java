// At every interval, prioritize the available task having the maximum remaining frequency.
// Greedy + Frequency & Cooldown Arrays
class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];
        int[] nextAvailable = new int[26];

        // Count task frequencies
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        int remaining = tasks.length;
        int time = 0;

        while (remaining > 0) {

            // Start the next CPU interval
            time++;

            int selectedTask = -1;
            int maxFreq = 0;

            // Find the most frequent available task
            for (int i = 0; i < 26; i++) {

                if (freq[i] > 0 && nextAvailable[i] <= time && freq[i] > maxFreq) {
                    maxFreq = freq[i];
                    selectedTask = i;
                }
            }

            // Execute the selected task
            if (selectedTask != -1) {
                freq[selectedTask]--;
                nextAvailable[selectedTask] = time + n + 1;
                remaining--;
            }

            // Otherwise, CPU remains idle
        }

        return time;
    }
}