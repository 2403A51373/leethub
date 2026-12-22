class Solution {
    public boolean isBipartite(int[][] graph) {
        int arr [] = new int[graph.length];
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < graph.length ;i++){
            if(arr[i] != 0){continue;}
            q.add(i);
            arr[i] = 1;
            while(!q.isEmpty()){
                int cur = q.poll();
                for(int j : graph[cur]){
                    if(arr[j] == arr[cur]){return false;}
                    else if(arr[j] == 0){
                        arr[j] = arr[cur]*-1;
                        q.add(j);
                    }
                }
            }
        }
        return true;
    }
}