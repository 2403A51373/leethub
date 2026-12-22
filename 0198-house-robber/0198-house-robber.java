class Solution {
    int dp [];
    int find(int nums[] , int idx){
        if(idx >= nums.length){ return 0;}
        if(dp[idx] != -1){return dp[idx];}
        int  p = nums[idx]+ find(nums , idx +2);
        int np = find(nums , idx+1);
        dp[idx] = Math.max(np,p);
        return dp[idx];
    }
    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return find(nums , 0);
    }
}