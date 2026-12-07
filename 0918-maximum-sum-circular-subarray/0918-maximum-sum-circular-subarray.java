class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int ms = Integer.MAX_VALUE;
        int cs = 0;
        int ccs = 0;
        int mms = Integer.MIN_VALUE;
        int t = 0;
        for(int i = 0 ; i < nums.length ; i++){
            cs = Math.min(nums[i] , nums[i] + cs);
            ms = Math.min(ms , cs);
            ccs = Math.max(nums[i] , nums[i] + ccs);
            mms = Math.max(mms , ccs);
            t = t + nums[i];
        }
        /*
        if(t - ms == 0){ return mms;}
        if(t - ms > mms){ return t-ms;}
        return mms;
        */
        if(mms <  0){
            return mms;
        }
        return Math.max(mms, t - ms);
    }
}