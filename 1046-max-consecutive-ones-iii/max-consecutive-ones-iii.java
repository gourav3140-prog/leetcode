class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int left= 0;
        int maxlen=0;
        int maxfreq=0;
        HashMap<Integer,Integer> map = new HashMap <> ();

        for(int right=0;right<n;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            maxfreq=Math.max(maxfreq,map.getOrDefault(1,0));

            while((right-left+1)-maxfreq > k){
                map.put(nums[left],map.get(nums[left])-1);
                left++;
            }
            maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}