class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int a [] = new int[1001];
        for(int i = 0 ; i < trips.length ; i++){
            int s = trips[i][1];
            int e = trips[i][2];
            a[s] = a[s] + trips[i][0];
            a[e] =  a[e] - trips[i][0];
        }
        int sum = 0;
        for(int i = 0 ; i < a.length ; i++){
            sum = sum + a[i];
            if(sum > capacity){return false;}
        }
        return true;
    }
}