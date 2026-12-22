class Solution {
    int dp [][];
    int find( int [][] m , int i , int j){
        if((i >= m.length || j >= m[0].length) ){ return 0;}
        if(m[i][j] == 1){return 0;}
        if(i == m.length-1 && j == m[0].length-1){ return 1;}
        if(dp[i][j] != -1){return dp[i][j];}
        int d = find(m , i+1 , j);
        int r = find(m , i , j+1);
        return dp[i][j] = d+r;
    }
    public int uniquePathsWithObstacles(int[][] m) {
        dp = new int[m.length][m[0].length];
        for(int r [] : dp){
            Arrays.fill(r,-1);
        }
        return find(m , 0 , 0);
    }
}