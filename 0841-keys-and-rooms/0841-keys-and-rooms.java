class Solution {
    void dfs(List<List<Integer>> rooms , int s , boolean vis []){
        if(vis[s]){return;}
        vis[s] = true;
        for(int i : rooms.get(s)){
            if(!vis[i]){    dfs(rooms, i ,vis);    }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int c = 0;
        boolean vis [] = new boolean[rooms.size()];
        for(int i = 0 ; i < rooms.size() ; i++){
            if(!vis[i]){
                c++;
                dfs(rooms,i,vis);
            }
        }
        if(c > 1){ return false;}
        return true;
    }
}