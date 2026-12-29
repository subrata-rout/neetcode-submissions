class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //count freq using a hashmap
        Map<Integer, Integer> map = new HashMap<>();

        for( int num :nums){
            map.put(num, map.getOrDefault(num, 0) +1);
        }

        //create a min heap based on the frq
        PriorityQueue<Integer> pq = new PriorityQueue<>((a , b) -> 
        map.get(a) -map.get(b));
        //add elements to the min heap
        for( int num :map.keySet()){
            pq.offer(num);
            //maintain heap size k
            if(pq.size()>k){
                pq.poll();
            }
        }

        //extract k most freq elements
        int[] result = new int[k];
        for(int i=0 ;i <k ;i++){
            result[i] = pq.poll();
        }
        return result;
    }
}
