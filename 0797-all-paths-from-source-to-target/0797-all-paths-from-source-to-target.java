class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    void dfs(int node, List<List<Integer>> adj, int dest, List<Integer> al) {
        al.add(node);
        if (node == dest) {    ans.add(new ArrayList<>(al));    }
        else {
            for (int i : adj.get(node)) {    dfs(i, adj, dest, al);    }
        }
        al.remove(al.size() - 1);
    }

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int s = 0;
        int d = graph.length - 1;
        int n = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {    adj.add(new ArrayList<>());    }
        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].length; j++) {
                adj.get(i).add(graph[i][j]);
            }
        }
        List<Integer> al = new ArrayList<>();
        dfs(s, adj, d, al);
        return ans;
    }
}
