class Solution {
    public int findfirst(int[] nums,int target){
        int n = nums.length;
        int left=0;
        int right = n-1;
        int ans = -1;
        while(left<=right){
            int guess = left+(right-left)/2;
            if(nums[guess]==target){
                ans =guess;
                right = guess-1;
            }
            else if(nums[guess]>target){
                right = guess-1;
            }
            else {
                left = guess+1;
            }
        }
        return ans;
    }

     public int findlast(int[] nums,int target){
        int n = nums.length;
        int left=0;
        int right = n-1;
        int ans = -1;
        while(left<=right){
            int guess = left+(right-left)/2;
            if(nums[guess]==target){
                ans =guess;
                left = guess+1;
            }
            else if(nums[guess]>target){
                right = guess-1;
            }
            else {
                left = guess+1;
            }
        }
        return ans;
    }

    public int[] searchRange(int[] nums, int target) {
        int first = findfirst(nums,target);
        int last = findlast(nums,target);
        return new int[]{first,last};
    }
}