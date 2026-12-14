class Solution {
    public void nextPermutation(int[] nums) {
        int id = -1;
        for(int i  = nums.length-1 ; i > 0 ; i--){
            if(nums[i] > nums[i-1]){
                id = i - 1;
                int v = nums[i-1];
                for(int j = nums.length - 1 ; j >= 0 ;j--){
                    if(nums[j] > v){
                        int t = nums[j];
                        nums[j] = v;
                        nums[id] = t;
                        break;
                    }
                }
                break;
            }
        }
        int j = nums.length -1;
        id++;
        while(id<j){
            int t = nums[j];
            nums[j] = nums[id];
            nums[id] = t;
            id++;j--;
        }
        

        
    }
}