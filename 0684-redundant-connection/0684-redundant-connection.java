class Solution {
    int par [];
    int find(int x){
        if(x == par[x]){return x;}
        return find(par[x]);
    }
    public int[] findRedundantConnection(int[][] arr) {
        int ans = -1;
        int n = arr.length;
        par = new int[n+1];
        for(int i = 1 ; i< n ; i++){    par[i] = i;    }
        for(int i = 0 ; i < n ;i++){
            int x = arr[i][0];
            int y = arr[i][1];
            int rx = find(x);
            int ry = find(y);
            if(rx != ry){
                par[rx] = y;
            }
            else{
                ans = i;
            }
        }
        return arr[ans];
    }
}