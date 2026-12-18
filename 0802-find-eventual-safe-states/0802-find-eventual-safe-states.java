class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<Integer> ans = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0 ; i < graph.length ; i++){    adj.add(new ArrayList<>());    }
        for(int i = 0 ; i < graph.length ; i++){
            for(int j = 0 ; j < graph[i].length ; j++){    adj.get(graph[i][j]).add(i);    }
        }
        int indeg[] = new int[adj.size()];
        for (ArrayList<Integer> al : adj) {
            for (int i : al) {    indeg[i]++;    }
        } 
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {    q.add(i);    }
        }
        while (!q.isEmpty()) {
            int n = q.poll();
            ans.add(n);
            for (int i : adj.get(n)) {
                indeg[i]--;
                if (indeg[i] == 0) {
                    q.add(i);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}