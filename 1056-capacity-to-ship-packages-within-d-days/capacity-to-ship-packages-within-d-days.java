class Solution {
    public boolean canContain(int[] arr,int days,int guess){
        int currentweight = 0;
        int daycount = 1;

        for(int i=0;i<arr.length;i++){
            if(currentweight+arr[i]<=guess){
                currentweight+=arr[i];
            }
            else{
                daycount++;
                currentweight = arr[i];
            }
        }
        return daycount<=days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low =0;
        int high = 0;
        
        for(int i:weights){
            low = Math.max(i,low);
            high+=i;
        }

        int ans = 0;

        while(low<=high){
            int guess = low + (high-low)/2;

            if(canContain(weights,days,guess)){
                ans = guess;
                high = guess-1;
            }
            else{
                low = guess+1;
            }
        }
        return ans;
    }
}