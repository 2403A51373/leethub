class Solution {
    public int orangesRotting(int[][] grid) {
        int c = 0;
        int m = grid.length;
        int n = grid[0].length;
        int f = 0;
        Queue<int []> q = new LinkedList<>();
        for(int i = 0 ; i < m ; i++){
            for(int j = 0; j < n ; j++){
                if(grid[i][j] == 2){    int h [] = {i,j};    q.add(h);}
                if(grid[i][j] == 1){f++;}
            }
        }
        if(f == 0){ return 0;}
        if(q.isEmpty()){return -1;}
        int dir [][] = { {0,-1} , {1,0} , {-1,0} , {0,1} };
        while(!q.isEmpty()){
            int s = q.size();
            for(int i = 0 ; i < s ; i++){
                int cur [] = q.poll();
                for(int d [] : dir){
                    int ni = cur[0]+d[0];
                    int nj = cur[1]+d[1];
                    if(ni >= 0 && ni < grid.length && nj >=0 && nj < grid[0].length && grid[ni][nj] == 1){
                        grid[ni][nj] = 2;
                        f--;
                        q.add(new int[]{ni,nj});
                    }
                }
            }
            c++;

        }
        if(f > 0){ return -1;}
        return c-1;
    }
}