class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int s = 0;
        int i = 0;
        int j = nums.length-1;
        while(i<=j){
            if(i==j){    s = Math.max(s , nums[i]);    }
            s = Math.max(s , nums[i]+nums[j]);
            i++;j--;
        }
        return s;
    }
}