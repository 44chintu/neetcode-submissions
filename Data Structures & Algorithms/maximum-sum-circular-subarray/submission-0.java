class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int minSum=nums[0];
        int maxSum=nums[0];
        int maxTotal=nums[0];
        int minTotal = nums[0];
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        for(int i=1;i<nums.length;i++){
            if(nums[i]>maxTotal+nums[i]){
                maxTotal = nums[i];
            }
            else{
                maxTotal+=nums[i];
            }
            if(nums[i]<minTotal+nums[i]){
                minTotal=nums[i];
            }
            else{
                minTotal = minTotal+nums[i];
            }
            minSum = Math.min(minTotal,minSum);
            maxSum = Math.max(maxTotal,maxSum);
        }
        if(maxSum<0) return maxSum;
        return Math.max(maxSum,(sum-minSum));
    }
}