class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        int c = 0;
        int p = k;
        for (int i = 0; i < tickets.length; i++) {    q.add(tickets[i]);    }
        while (!q.isEmpty()) {
            int cur = q.poll() - 1;
            c++;
            if (cur == 0 && p == 0) {    return c;    }
            if (cur > 0) {    q.add(cur);    }
            if (p == 0) {    p = q.size() - 1;    }
            else {    p--;    }
        } 
        return c;
    }
}
