class Solution {

    public int[] findPeakGrid(int[][] mat) {
        int n = mat[0].length;
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int maxRow = findMaxRow(mat, mid); // Find maximum element in middle column

            int curr = mat[maxRow][mid];

            // Retrieve left and right neighbours
            int left = mid > 0 ? mat[maxRow][mid - 1] : -1;

            int right = mid < n - 1 ? mat[maxRow][mid + 1] : -1;

            if (curr > left && curr > right) {
                return new int[]{maxRow, mid};  // Peak found
            }
            else if (left > curr) {
                high = mid - 1;  // Search left half
            }
            else {
                low = mid + 1; // Search right half
            }
        }

        return new int[]{-1, -1};  // Unreachable under the given constraints
    }

    // Find the row containing the maximum element in the given column
    public int findMaxRow(int[][] mat, int col) {
        int m = mat.length;
        int maxRow = 0;

        for (int row = 1; row < m; row++) {
            if (mat[row][col] > mat[maxRow][col]) {
                maxRow = row;
            }
        }

        return maxRow;
    }
}