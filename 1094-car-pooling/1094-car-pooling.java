// - from is inclusive.
// - to is exclusive.
// because from and to are 0 <= from < to <= 1000, so our droping and pick up points are fixed in a range
class Solution {
    public boolean carPooling(int[][] trips, int capacity) {

        int[] passengers = new int[1001];

        for (int[] trip : trips) {

            int numPassengers = trip[0];
            int from = trip[1];
            int to = trip[2];

            // Update occupancy at affected locations
            for (int i = from; i < to; i++) {
                passengers[i] += numPassengers;
            }
        }

        // Check whether capacity is exceeded
        for (int count : passengers) {

            if (count > capacity) {
                return false;
            }
        }

        return true;
    }
}