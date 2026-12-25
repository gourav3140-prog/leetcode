class Solution {
    public int find(int m,int n,int target){
        int count =0;

        for(int i =1;i<=m;i++){
            count+= Math.min(n,target/i);
        }

        return count;
        
    }

    public int findKthNumber(int m, int n, int k) {
       

        int low = 1;
        int high = m*n;
         int result = -1;
        while(low<=high){
            int guess= low + (high-low)/2;
            int ans = find(m,n,guess);

            if(ans < k){
                low = guess+1;
            }
            else{
                result = guess;
                high = guess-1;
            }
        }
        return result;
    }
    }
