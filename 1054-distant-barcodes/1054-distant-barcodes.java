class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = barcodes.length;
        int[] res = new int[n];
        int k = 0;
        int m = 0;
        for(int barcode : barcodes){
            map.merge(barcode,1,Integer::sum);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(map.get(b),map.get(a)));
        for(int key : map.keySet()){
            pq.offer(key);
        }
        int prev = -1;
        while (!pq.isEmpty()) {
            int curr = pq.poll();
            res[k++] = curr;
            map.put(curr, map.get(curr) - 1);

            // Now that a different barcode was placed, re-add the previous one if it still has count > 0
            if (prev != -1 && map.get(prev) > 0) {
                pq.offer(prev);
            }

            prev = curr;
        }
        return res;
    }
}