class Solution {
    int dp[];
    int find(int nums[], int idx, int end) {
        if (idx > end) {    return 0;    }
        if (dp[idx] != -1) {    return dp[idx];    }
        int p = nums[idx] + find(nums, idx + 2, end);
        int np = find(nums, idx + 1, end);
        return dp[idx] = Math.max(p, np);
    }

    public int rob(int[] nums) {
        if (nums.length == 1) {    return nums[0];    }   
        dp = new int[nums.length];    
        Arrays.fill(dp, -1);
        int a = find(nums, 0, nums.length - 2);   
        Arrays.fill(dp, -1);
        int b = find(nums, 1, nums.length - 1); 
        return Math.max(a, b);
    }
}
