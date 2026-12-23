class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int low =0;
        int high = n-1;
        int ans =0;

        while(low<=high){
            int guess = low+(high-low)/2;
            if(citations[guess]>= n-guess){
                ans = n-guess;
                high = guess-1;
            }
            else{
                low = guess+1;
            }
        }
        return ans;
    }
}