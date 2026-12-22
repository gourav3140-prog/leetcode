class Solution {
    public long hours(int[] a,int n,int speed){
        long h= 0;
        for(int i=0;i<n;i++){
            h = h + (a[i]/speed);
            if(a[i]%speed != 0){
                h++;
            }
        }
        return h;
    }

    public int MaxOfArray(int[] a){
        int max = a[0];
        for(int i = 1;i<a.length;i++){
            max = Math.max(a[i],max);
        }
        return max;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int low = 1;
        int high = MaxOfArray(piles);
        int ans = -1;

        while(low<=high){
            int guess = low + (high-low)/2;

            long k = hours(piles,n,guess);
            if(k>h){
                low = guess+1;
            }
            else{
                ans = guess;
                high =guess-1;
            }
        }
        return ans;
    }
}