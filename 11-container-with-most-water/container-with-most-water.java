class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n-1;
        int maxArea = Integer.MIN_VALUE;
        while(left<right){
            int width = right-left;
        int high = Math.min(height[left],height[right]);
            int area = width*high;
            maxArea = Math.max(area,maxArea);

            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
}