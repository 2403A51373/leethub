class Solution {
    public int maxProduct(int[] nums) {
        /*
        int p = Integer.MIN_VALUE;
        int p1 = 1;
        int mp = 0;
        int c = 0;
        int z  = 0;
        for(int i = 0 ; i < nums.length ;i++){
            p = Math.max( nums[i] , nums[i] * p);
            p1 = p1*nums[i];
            if(nums[i] < 0){    c++;    }
            if(nums[i] == 0){    z++;    }
            mp = Math.max(p ,mp);
        }
        if(c%2==0 && z == 0){ return p1;}
        return mp;
        */
        int ps = 1;
        int sp = 1;
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i < nums.length ; i++){
            ps =  ps * nums[i];
            max = Math.max(max,ps);
            if(ps == 0){ ps = 1;}
        }
        for(int i = nums.length - 1 ; i >=0 ; i--){
            sp = sp * nums[i];
            max = Math.max(max,sp);
            if(sp == 0){ sp = 1;}
        }
        return max;
    }
}