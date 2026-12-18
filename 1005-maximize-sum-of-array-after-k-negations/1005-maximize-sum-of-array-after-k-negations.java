class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int i = 0;
        while (k > 0 && i < nums.length && nums[i] < 0) {
            nums[i] = nums[i] * -1;
            i++;
            k--;
        }
        if (k % 2 == 1) {
            Arrays.sort(nums);
            nums[0] = nums[0] * -1;
        }
        int s = 0;
        for(int j = 0 ; j < nums.length ; j++ ){
            s = s + nums[j];
        }
        return s;
    }
}