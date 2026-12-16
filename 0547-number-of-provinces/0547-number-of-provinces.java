class Solution {
    public int findCircleNum(int[][] m) {
        int n = m.length;
        int c = 0; 
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        for (int j = 0; j < n; j++) {
            if (!vis[j]) {
                c++; 
                q.offer(j);
                vis[j] = true;
                while (!q.isEmpty()) {
                    int cur = q.poll();
                    for (int s = 0; s < n; s++) {
                        if (m[cur][s] == 1 && !vis[s]) {
                            vis[s] = true;
                            q.offer(s);
                        }
                    }
                }
            }
        }
        return c;
    }
}
