class Solution {
    public int maximumSum(int[] arr) {
        int n= arr.length;
        int nodelete = arr[0];
        int onedelete = Integer.MIN_VALUE;
        int ans = arr[0];

        for(int i= 1;i<n;i++){
            int prevnodelete = nodelete;
            int prevonedelete = onedelete;

            nodelete = Math.max(arr[i],nodelete+arr[i]);

            int v2;
            if(prevonedelete == Integer.MIN_VALUE){
                v2 = arr[0];
            }
            else{
                v2 = prevonedelete+arr[i];
            }

            onedelete = Math.max(v2,prevnodelete);

            ans = Math.max(ans,Math.max(nodelete,onedelete));
        }
        return ans;
    }
}