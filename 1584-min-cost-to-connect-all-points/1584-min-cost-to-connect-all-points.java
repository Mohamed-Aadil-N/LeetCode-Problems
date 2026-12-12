class Solution {
    static int[] parent;
    static int[] size;

    public static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    public static boolean union(int u, int v) {
        int rootu = find(u);
        int rootv = find(v);

        if (rootu == rootv) return false;

        if (size[rootu] < size[rootv]) {
            parent[rootu] = rootv;
            size[rootv] += size[rootu];
        } else {
            parent[rootv] = rootu;
            size[rootu] += size[rootv];
        }
        return true;
    }

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) return 0;

        // 1. Build all pairwise edges: {u, v, manhattanDistance}
        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int dist = Math.abs(points[i][0] - points[j][0]) 
                         + Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[]{i, j, dist});
            }
        }

        // 2. Sort edges by weight ascending
        edges.sort((a, b) -> Integer.compare(a[2], b[2]));

        // 3. Initialize DSU
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // 4. Kruskal's MST
        int totalCost = 0;
        int edgesUsed = 0;

        for (int[] edge : edges) {
            if (union(edge[0], edge[1])) {
                totalCost += edge[2];
                edgesUsed++;
                if (edgesUsed == n - 1) break;
            }
        }

        return totalCost;
    }
}