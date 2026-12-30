// In this problem, we will use the even-odd index pattern to determine which half contains the answer.
// Normally, each pair occupies two positions. Therefore, the next pair starts at another even index.
// But the single element occupies only one position, shifting the pairing pattern by one index.
// The single element is the point where the pairing pattern changes.
// Also, the single element must always be at an even index because all elements before it occur in pairs.

// Case A: Mid is odd and matches its previous element. The single element is on the right. low = mid + 1
// Case B: Mid is odd and matches its next element. The single element is on the left.
// high = mid - 1

class Solution {
    public int singleNonDuplicate(int[] nums) {

        int n = nums.length;

        // Boundary conditions
        if (n == 1) return nums[0];

        if (nums[0] != nums[1]) return nums[0];

        if (nums[n - 1] != nums[n - 2]) return nums[n - 1];

        int low = 1;
        int high = n - 2;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Check whether mid is the answer
            if (nums[mid] != nums[mid - 1] && nums[mid] != nums[mid + 1]) {
                return nums[mid];
            }

            // We are before the single element
            if ((mid % 2 == 0 && nums[mid] == nums[mid + 1]) ||
                (mid % 2 == 1 && nums[mid] == nums[mid - 1])) {

                low = mid + 1;

            } 
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}