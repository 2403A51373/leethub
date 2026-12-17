class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new LinkedList<>();
        int ans [] = new int[nums.length-k+1];
        int j = 0;
        int i = 0;
        
        while(i < nums.length){
            if(!dq.isEmpty() && dq.peekFirst() <= i-k ){dq.poll();}
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]){  
                dq.pollLast(); 
            }
            dq.addLast(i);
            if(i >= k-1){
                ans[j] = nums[dq.peekFirst()];
                j++;
            }
            i++;
        }
        return ans;
    }
}