class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> hm = new HashMap<>();
        int ans [] = new int [k];
        for(int i : nums){
            hm.put(i , hm.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue((a,b) -> hm.get(b) - hm.get(a));
        for(int i : hm.keySet()){
            pq.add(i);
        }
        int j = 0;
        while(k!=0){
            ans[j] = pq.poll();
            j++;k--;
        }
        return ans;

    }
}