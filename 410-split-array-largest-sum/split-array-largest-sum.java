class Solution {
    public boolean canSplit(int[] arr,int k,int guess){
        int count =1;
        int currentsum =0;

        for(int i=0;i<arr.length;i++){
            if(currentsum+arr[i]<=guess){
                currentsum+=arr[i];
            }
            else{
                count++;
                currentsum = arr[i];
            }
        }
        return count<=k;
    }

    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int low =0;
        int high = 0;

        for(int i : nums){
            low = Math.max(low,i);
            high+=i;
        }
        int ans =0;

        while(low<=high){
            int guess = low + (high-low)/2;

            if(canSplit(nums,k,guess)){
                ans = guess;
                high =guess-1;
            }
            else{
                low = guess+1;
            }
        }
        return ans;

    }
}