class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones){
            pq.offer(stone);
        }

        while(pq.size()>1){
            int n = pq.poll();
            int m = pq.poll();

            pq.offer(n-m);
        }
        
        return pq.peek();
    }
}