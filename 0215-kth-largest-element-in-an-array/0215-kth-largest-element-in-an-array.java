class Solution {
    public int findKthLargest(int[] nums, int k) {
        // Default PriorityQueue is a Min-Heap (stores values directly)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // Kick out the smallest element
            }
        }

        // The root of the size-K Min-Heap is the Kth largest element
        return minHeap.peek();
    }
}
