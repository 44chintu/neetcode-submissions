class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int minSum = nums[0];
        int maxSum = nums[0];
        int maxTotal = nums[0];
        int minTotal = nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i]+maxTotal){
                maxTotal = nums[i];
            }
            else{
                maxTotal+=nums[i];
            }
            if(nums[i]<nums[i]+minTotal){
                minTotal = nums[i];
            }
            else{
                minTotal+=nums[i];
            }
            maxSum = Math.max(maxSum,maxTotal);
            minSum = Math.min(minSum,minTotal);
        }
        return Math.max(maxSum,Math.abs(minSum));
    }
}
