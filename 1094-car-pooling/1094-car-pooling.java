// - from is inclusive.
// - to is exclusive.
// because from and to are 0 <= from < to <= 1000, so our droping and pick up points are fixed in a range
class Solution {
    public boolean carPooling(int[][] trips, int capacity) {

        int[] diff = new int[1001];

        // Record pickup and drop-off events
        for (int[] trip : trips) {

            int numPassengers = trip[0];
            int from = trip[1];
            int to = trip[2];

            diff[from] += numPassengers;
            diff[to] -= numPassengers;
        }

        // Calculate running prefix sum
        int passengers = 0;

        for (int change : diff) {

            passengers += change;

            if (passengers > capacity) { // Check capacity
                return false;
            }
        }

        return true;
    }
}