class Solution {
    
    int find(int nums [] , int i , int s , int t ){
        if(i >= nums.length){ 
            if(s == t){ return 1;}
            else {return 0;}
        }
        return find(nums,i+1, s-nums[i],t) + find(nums,i+1, s+nums[i],t);
    }
    public int findTargetSumWays(int[] nums, int target) {
        
        return find(nums,0,0,target);
    }
}