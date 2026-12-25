class Solution {
    public int find(int[][] arr,int n,int m,int target){
        int row= n-1;
        int col = 0;
        int count =0;

        while(row>=0 && col<m){
            if(arr[row][col]>target){
                row--;
            }
            else if(arr[row][col]<=target){
                count+=row+1;
                col++;
            }
        }
        return count;
    }

    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int m = matrix[0].length;

        int low = matrix[0][0];
        int high = matrix[n-1][m-1];
         int result = -1;
        while(low<=high){
            int guess= low + (high-low)/2;
            int ans = find(matrix,n,m,guess);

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