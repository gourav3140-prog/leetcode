class Solution {
    public boolean canMake(int[] a,int m,int k,int days){
        int flowers =0;
        int bouqets =0;
        for(int i= 0;i<a.length;i++){
            if(a[i]<=days){
                flowers++;
                if(flowers == k){
                    bouqets++;
                    flowers = 0;
                }
            }
            else{
                flowers = 0;
            }
        }
        return bouqets>= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
         int n= bloomDay.length;

        if((long)m*k>n){
            return -1;
        }

       
        int low= Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        int ans = -1;

        for(int i=0;i<n;i++){
            low = Math.min(low,bloomDay[i]);
            high = Math.max(high,bloomDay[i]);
        }

        while(low<=high){
            int guess = low + (high-low)/2;

            if(canMake(bloomDay,m,k,guess)){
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