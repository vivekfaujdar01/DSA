// in this our search space is low = 1 and high = max(nums)
// in this we will choose minimum value in this range check if is possible to split in maxOperation condition
// required bags = ceil(balls/penality)
// required operaations = required bags - 1

class Solution {

    public int minimumSize(int[] nums, int maxOperations) {

        int low = 1;
        int high = 0;

        // Find the upper boundary
        for (int balls : nums) {
            high = Math.max(high, balls);
        }

        int answer = high;

        // Binary search on answer
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (isPossible(nums, maxOperations, mid)) {
                answer = mid;
                high = mid - 1; // Try to minimize the penalty
            } 
            else {
                low = mid + 1; // We need a larger penalty
            }
        }

        return answer;
    }

    private boolean isPossible(int[] nums, int maxOperations, int penalty) {

        long operations = 0;

        for (int balls : nums) {

            if (balls % penalty == 0) {
                operations += balls / penalty - 1;
            } else {
                operations += balls / penalty;
            }
        }

        return operations <= maxOperations;
    }
}