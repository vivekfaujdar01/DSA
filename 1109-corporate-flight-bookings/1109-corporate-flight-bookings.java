class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] ans = new int[n];
        int k = bookings.length;

        for(int[] i : bookings){
            int l = i[0];
            int r = i[1];
            
            ans[l-1] += i[2];
            if(r < n) ans[r] -= i[2];
        }
        for(int i = 1 ; i < n ; i++){
            ans[i] = ans[i-1] + ans[i];
        }
        return ans;
    }
}