class Solution {

       public boolean canAllocate(int[] arr,long k, int guess){
        long childrens = 0;
        for(int i= 0;i<arr.length;i++){
            childrens+=arr[i]/guess;
            if(childrens>=k){
                return true;
            }
        }
        return false;
       }

    public int maximumCandies(int[] candies, long k) {
        int n = candies.length;
        int max =0;
        for(int i=0;i<n;i++){
            max= Math.max(candies[i],max);
        }

        int low = 1;
        int high = max;
        int ans = 0;

        while(low<=high){
            int guess = low + (high-low)/2;

            if(canAllocate(candies,k,guess)){
                ans = guess;
                low = guess+1;
            }
            else{
                high = guess-1;
            }
        }
        return ans;
    }
}