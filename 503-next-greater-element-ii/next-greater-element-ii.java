class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n= nums.length;
        int[] result = new int[n];
        Arrays.fill(result,-1);

        Stack<Integer> st = new Stack <> ();

        for(int i=0;i<2*n;i++){
            int idx = i%n;
        while(!st.isEmpty() && nums[st.peek()]<nums[idx]){
            int index=st.pop();
            result[index] = nums[idx];
            
        }
        if(i<n){
            st.push(idx);
        }

        }
        return result;


    }
}