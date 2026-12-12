class Solution {
    static int[] parent;
    static int[] size;
    static int components;
    public static int find(int x){
        if(parent[x]==x) return x;
        return parent[x] = find(parent[x]);
    }
    public static boolean union(int u , int v){
        int rootu = find(u);
        int rootv = find(v);

        if(rootu == rootv) return false;

        else{
            if(size[rootu] < size[rootv]){
                parent[rootu] = rootv;
                size[rootv] = size[rootv] + size[rootu];
            }
            else{
                parent[rootv] = rootu;
                size[rootu] = size[rootu] + size[rootv];
            }
            components--;
            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n+1];
        size = new int[n+1];
        for(int i=0 ; i<n ; i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(int[] edge : edges){
            if(union(edge[0],edge[1]) == false)
            return edge;
        }
        return edges[n-1];
    }
}