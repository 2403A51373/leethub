class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<Integer> ans = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {    adj.add(new ArrayList<>());    }
        for (int[] p : prerequisites) {
            int i = p[0];
            int j = p[1];
            adj.get(j).add(i);
        }
        int indeg[] = new int[adj.size()];
        for (ArrayList<Integer> al : adj) {
            for (int i : al) {
                indeg[i]++;
            }
        } 
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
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
        return ans.size() == numCourses;
    }
}