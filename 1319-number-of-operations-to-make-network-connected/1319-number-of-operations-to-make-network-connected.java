class Solution {
    static int[] parent;
    static int[] size;
    public static int find(int x){
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }
    public static boolean union(int u,int v){
        int rootu = find(u);
        int rootv = find(v);

        if(rootu == rootv){
            return false;
        }
        else{
            if(size[rootu] < size[rootv]){
                parent[rootu] = rootv;
                size[rootv] = size[rootv] + size[rootu];
            }
            else{
                parent[rootv] = rootu;
                size[rootu] = size[rootu] + size[rootv];
            }
        }
        return true;
    }
    public int makeConnected(int m, int[][] connections) {
        int n = connections.length;
        if(n < m-1) return -1;
        parent = new int[m+1];
        size = new int[m+1];
        int count = m;
        for(int i=0 ; i<m ; i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(int[] connection : connections){
            if(union(connection[0],connection[1])){
                count--;
            }
        }
        return count-1;
    }
}