class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        // 1. Compare by value in nums, while storing INDICES
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(nums[a], nums[b])
        );
        
        int[] n = new int[k];
        
        for (int i = 0; i < nums.length; i++) {
            pq.offer(i);
        }
        
        while (pq.size() > k) {
            pq.poll();
        }
        
        for (int i = 0; i < k; i++) {
            n[i] = pq.poll();
        }
        
        Arrays.sort(n);
        
        for (int i = 0; i < k; i++) {
            n[i] = nums[n[i]];
        }
        
        return n;
    }
}
