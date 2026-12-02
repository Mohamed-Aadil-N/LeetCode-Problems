class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.merge(num,1,Integer::sum);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(map.get(a),map.get(b)));
        for(int num : map.keySet()){
            pq.offer(num);
            if(pq.size()>k){
                pq.poll();
            }
        }
        for(int i=0 ; i<k ; i++){
            res[i] = pq.poll();
        }
        return res;
    }
}