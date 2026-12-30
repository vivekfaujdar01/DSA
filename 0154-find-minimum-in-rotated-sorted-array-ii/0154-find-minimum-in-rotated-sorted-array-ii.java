// duplicate-handling technique from LeetCode 81
class Solution {
    public int findMin(int[] nums) {

        int low = 0;
        int high = nums.length - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Handle ambiguous duplicates
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {

                ans = Math.min(ans, nums[low]);

                low++;
                high--;
                continue;
            }

            // Left half is sorted
            if (nums[low] <= nums[mid]) {

                ans = Math.min(ans, nums[low]);
                low = mid + 1;
            }
            // Right half is sorted
            else {

                ans = Math.min(ans, nums[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }
}