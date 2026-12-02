class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String,Integer> map = new HashMap<>();
        for(String word : words){
            map.merge(word,1,Integer::sum);
        }
        PriorityQueue<String> pq = new PriorityQueue<>(
            (a, b) -> !map.get(a).equals(map.get(b))
                ? Integer.compare(map.get(a), map.get(b))
                : b.compareTo(a)
        );
        for(String word : map.keySet()){
            pq.offer(word);
            if(pq.size()>k){
                pq.poll();
            }
        }
        String[] res = new String[k];
        for(int i=k-1;i>=0;i--){
            res[i] = pq.poll();
        }

        return Arrays.asList(res);
    }
}