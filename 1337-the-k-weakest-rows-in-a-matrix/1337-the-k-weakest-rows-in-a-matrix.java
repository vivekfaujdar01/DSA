// Binary search + sorting
class Solution {

    public int[] kWeakestRows(int[][] mat, int k) {

        int m = mat.length;

        int[][] soldiers = new int[m][2];
        int[] ans = new int[k];

        // Count soldiers using Binary Search
        for (int i = 0; i < m; i++) {

            int count = countSoldiers(mat[i]);

            soldiers[i][0] = count;
            soldiers[i][1] = i;
        }

        // Sort by soldier count, then row index
        Arrays.sort(soldiers, (a, b) -> {

            if (a[0] == b[0]) {
                return Integer.compare(a[1], b[1]);
            }

            return Integer.compare(a[0], b[0]);
        });

        // Extract k weakest row indices
        for (int i = 0; i < k; i++) {
            ans[i] = soldiers[i][1];
        }

        return ans;
    }

    private int countSoldiers(int[] row) {

        int low = 0;
        int high = row.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (row[mid] == 1) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }
}