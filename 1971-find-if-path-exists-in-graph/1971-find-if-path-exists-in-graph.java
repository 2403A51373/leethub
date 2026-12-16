class Solution {
    boolean ans;
    void dfs(ArrayList<ArrayList<Integer>> adj, int source,int destination , boolean vis []){
        if(vis[source]==true){return;}
        if(ans){return;}
        if(source == destination){ ans = true; return;}
        vis[source] = true;
        for(int i : adj.get(source)){
            if(!vis[i]){ dfs(adj,i,destination,vis);}
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n ; i++){
            adj.add(new ArrayList<>());
        }
        for(int arr [] : edges){
            int u = arr[0];
            int v = arr[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean vis [] = new boolean[adj.size()];
        dfs(adj , source , destination ,vis);
        return ans;
        
    }
}