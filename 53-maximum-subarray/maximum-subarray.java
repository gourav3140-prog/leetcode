class Solution {
    public int maxSubArray(int[] nums) {
        int n= nums.length;
        int sum = nums[0];
        int bestsum=nums[0];
        for(int i = 1;i<n;i++){
            sum = Math.max(nums[i],sum+nums[i]);
            bestsum = Math.max(bestsum,sum);
        }
        return bestsum;
    }
}