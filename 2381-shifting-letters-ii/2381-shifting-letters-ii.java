// Difference array + prefix sum
class Solution {
    public String shiftingLetters(String s, int[][] shifts) {

        int n = s.length();
        char[] arr = s.toCharArray();
        int[] diff = new int[n + 1];

        // Build the difference array
        for (int i = 0; i < shifts.length; i++) {

            int start = shifts[i][0];
            int end = shifts[i][1];
            int direction = shifts[i][2];

            int delta = direction == 1 ? 1 : -1;

            diff[start] += delta;
            diff[end + 1] -= delta;
        }

        // Calculate prefix sums
        int[] netShift = new int[n];
        netShift[0] = diff[0];

        for (int i = 1; i < n; i++) {
            netShift[i] = netShift[i - 1] + diff[i];
        }

        // Apply accumulated shifts
        for (int i = 0; i < n; i++) {

            int position = arr[i] - 'a';

            int newPosition = ((position + netShift[i]) % 26 + 26) % 26;

            arr[i] = (char) ('a' + newPosition);
        }

        return new String(arr);
    }
}