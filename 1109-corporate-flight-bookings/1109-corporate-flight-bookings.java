class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int a [] = new int[n];
        for(int i = 0 ; i < bookings.length ; i++){
            int s = bookings[i][0];
            int e = bookings[i][1];
            for(int j = s ; j <= e ; j++){
                a[j-1] = a[j-1] + bookings[i][2];
            }
        }
        return a;
    }
}