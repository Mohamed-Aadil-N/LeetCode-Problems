class Solution {
    static int components;
    static int[] parent;
    static int[] size;
    public static int find(int x){
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }
    public static boolean union(int u , int v){
        int rootu = find(u);
        int rootv = find(v);

        if(rootu == rootv) return false;

        else{
            if(size[rootu]<size[rootv]){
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
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        components = n;
        parent = new int[n];
        size = new int[n];
        for(int i=0 ; i<n ; i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<n ; j++){
                if(isConnected[i][j] == 1){
                    union(i,j);
                }
            }
        }
        return components;
    }
}