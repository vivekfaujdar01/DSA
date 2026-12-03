class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {

        int m = mat.length;
        int n = mat[0].length;
        int[] soldiers = new int[m];
        int[] ans = new int[k];

        // Count soldiers in each row
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                soldiers[i] += mat[i][j];
            }
        }

        // Find k weakest rows
        for (int i = 0; i < k; i++) {

            int minIndex = -1;
            int minSoldiers = Integer.MAX_VALUE;

            for (int j = 0; j < m; j++) {

                if (soldiers[j] < minSoldiers) {
                    minSoldiers = soldiers[j];
                    minIndex = j;
                }
            }

            // Store the weakest row index
            ans[i] = minIndex;

            // Prevent selecting this row again
            soldiers[minIndex] = Integer.MAX_VALUE;
        }

        return ans;
    }
}