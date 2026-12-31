// missing = arr[index] - (index + 1)
class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int missing = arr[mid] - (mid + 1);

            if (missing >= k) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        // If kth missing number is before the first element
        if (ans == 0) {
            return k;
        }

        // Move to the previous index
        int prevIndex = ans - 1;

        // Get the value at the previous index
        int prevValue = arr[prevIndex];

        // Calculate missing numbers before previous value
        int missing = prevValue - (prevIndex + 1);

        // Calculate how many more missing numbers we need
        int remaining = k - missing;

        // Find the kth missing positive number
        return prevValue + remaining;
    }
}