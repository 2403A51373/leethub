class Solution {
    void dfs(ArrayList<ArrayList<Integer>> adj, int s, boolean[] vis) {
        if(vis[s]){return;}
        vis[s] = true; 
        for (int i : adj.get(s)) {
            if (!vis[i]) {    dfs(adj, i, vis);    }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int c = 0;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {    adj.add(new ArrayList<>());    } 
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {    adj.get(i).add(j);    }
            }
        } 
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                c++;
                dfs(adj, i, vis);
            }
        }
        return c;
    }
}
