class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int n = points.length;
        int res = 0;

        for (int i = 0; i < n; i++) {
            // Fresh map for each anchor point 'i' (squaredDistance -> count)
            Map<Integer, Integer> map = new HashMap<>();

            for (int j = 0; j < n; j++) {
                if (i != j) {
                    int y2 = points[j][1];
                    int y1 = points[i][1];
                    int x2 = points[j][0];
                    int x1 = points[i][0]; // Fixed index from [1] to [0]

                    int dx = x2 - x1;
                    int dy = y2 - y1;
                    int dis = dx * dx + dy * dy;

                    map.merge(dis, 1, Integer::sum);
                }
            }

            // Add all ordered pairs (j, k) at the same distance from 'i'
            for (int freq : map.values()) {
                res += freq * (freq - 1);
            }
        }

        return res;
    }
}
