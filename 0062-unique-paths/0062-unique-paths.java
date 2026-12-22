class Solution {
    int dp [][];
    int find(int m , int n , int i , int j){
        if(i == m-1 && j == n-1){ return dp[i][j] = 1;}
        if(i >=m || j >=n){ return 0;}
        if(dp[i][j] != -1){ return dp[i][j];}
        int d = find(m,n,i+1,j);
        int r = find(m,n,i,j+1);
        return dp[i][j] = d+r;
    }
    public int uniquePaths(int m, int n) {
        dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return find(m,n,0,0);
    }
}