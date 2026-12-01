class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;

        // 1. Sort indices based on their score in descending order
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(score[b], score[a])
        );

        for (int i = 0; i < n; i++) {
            pq.offer(i);
        }

        String[] res = new String[n];
        int rank = 1;

        while (!pq.isEmpty()) {
            // 2. Poll ONCE per iteration to get the athlete's original index
            int idx = pq.poll();

            // 3. Assign medal/rank based on 'rank', store at 'res[idx]'
            if (rank == 1) {
                res[idx] = "Gold Medal";
            } else if (rank == 2) {
                res[idx] = "Silver Medal";
            } else if (rank == 3) {
                res[idx] = "Bronze Medal";
            } else {
                res[idx] = String.valueOf(rank);
            }
            rank++;
        }

        return res;
    }
}
