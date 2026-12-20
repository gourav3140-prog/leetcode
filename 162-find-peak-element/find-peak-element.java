class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int low =0;
        int high = n-1;
       int ans = 0;
        while(low<high){
            int guess = low+(high-low)/2;
           if(nums[guess]>nums[guess+1]){
             high = guess;
           }
           else{
            low= guess+1;
           }
          
        }
        return low;
    }
}