class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int left=0;
        int maxlen= 0;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int right=0;right<n;right++){
            int fruit = fruits[right];
            map.put(fruit,map.getOrDefault(fruit,0)+1);

            while(map.size()>2){
                int leftfruit = fruits[left];
                map.put(leftfruit,map.get(leftfruit)-1);

                if(map.get(leftfruit)==0){
                    map.remove(leftfruit);
                }
                left++;
            }
           
                maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}