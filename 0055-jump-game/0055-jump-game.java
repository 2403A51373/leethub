class Solution {
    public boolean canJump(int[] nums) {
        int m = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if( i > m){ return false;}
            if( m >= nums.length){return true;}
            m = Math.max(m , i+nums[i]);
        }
        return true;
    }
}