// - from is inclusive.
// - to is exclusive.
// because from and to are 0 <= from < to <= 1000, so our droping and pick up points are fixed in a range
// we are calculating occupancy of passengers in vehicle at each location by iterating thorugh all locations 
class Solution {
    public boolean carPooling(int[][] trips, int capacity) {

        for (int location = 0; location <= 1000; location++) {

            int passengers = 0;

            for (int[] trip : trips) {

                int numPassengers = trip[0];
                int from = trip[1];
                int to = trip[2];

                if (from <= location && location < to) {
                    passengers += numPassengers;
                }
            }

            if (passengers > capacity) {
                return false;
            }
        }

        return true;
    }
}