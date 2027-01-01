// Lower bound: The minimum possible elapsed time is: low=min(time)
// Because no bus can complete even one trip before the fastest bus completes its first trip.
// Upper bound: min(time) * totalTrips
class Solution {

    public long minimumTime(int[] time, int totalTrips) {

        int minTime = Integer.MAX_VALUE;

        for (int busTime : time) {
            minTime = Math.min(minTime, busTime);
        }

        long low = minTime;
        long high = (long) minTime * totalTrips;

        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (canComplete(time, mid, totalTrips)) {
                ans = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public boolean canComplete( int[] time, long elapsedTime, int totalTrips) {

        long completedTrips = 0;

        for (int busTime : time) {
            completedTrips += elapsedTime / busTime;

            if (completedTrips >= totalTrips) {
                return true;
            }
        }

        return false;
    }
}
