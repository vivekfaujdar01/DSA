// Difference Array + Prefix Sum
class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {

        int[] diff = new int[n + 1];
        int[] answer = new int[n];

        // Perform boundary updates
        for (int[] booking : bookings) {

            int first = booking[0];
            int last = booking[1];
            int seats = booking[2];

            diff[first - 1] += seats;
            diff[last] -= seats;
        }

        // Calculate prefix sum
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            answer[i] = sum;
        }

        return answer;
    }
}