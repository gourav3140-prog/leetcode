class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->map.get(a)-map.get(b));

        for(int num : map.keySet()){
            if(pq.size()<k){
                pq.add(num);
                continue;
            }
            else{
                if(map.get(num)>map.get(pq.peek())){
                    pq.poll();
                    pq.add(num);
                }
                else{
                    continue;
                }
            }
        }

        int[] result = new int[k];
        int i = 0;
        while(!pq.isEmpty()){
            result[i]=pq.peek();
            pq.poll();
            i++;
        }

        return result;
    }
}