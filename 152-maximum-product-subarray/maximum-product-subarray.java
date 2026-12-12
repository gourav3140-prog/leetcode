class Solution {
    public int maxProduct(int[] nums) {
        int n= nums.length;
        int end = nums[0];
        int minend = nums[0];
        int maxend = nums[0];
        int ans= nums[0];

        for(int i= 1;i<n;i++){
            int v1= nums[i];
            int v2= v1*minend;
            int v3= v1*maxend;
            
            minend = Math.min(v1,Math.min(v2,v3));
            maxend = Math.max(v1,Math.max(v2,v3));

            ans = Math.max(ans,Math.max(minend,maxend));
        }
        return ans;
    }
}