class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> hm = new HashMap<>();
        int ans [] = new int [k];
        for(int i : nums){
            hm.put(i , hm.getOrDefault(i,0)+1);
        }
        List<Integer> l = new ArrayList<>(hm.keySet());
        l.sort((a,b)-> hm.get(b) - hm.get(a));
        for(int i = 0;  i < k ; i++){
            ans[i] = l.get(i);
        }
        return ans;

    }
}