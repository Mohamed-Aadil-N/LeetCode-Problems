class Solution {
    public static boolean dfs(int index,List<List<Integer>> graph,boolean[] visited,int destination){
        visited[index] = true;
        if(index == destination) return true;
        for(int neighbour : graph.get(index)){
            if(!visited[neighbour]){
                if(dfs(neighbour,graph,visited,destination)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source == destination) return true;
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0 ; i<=n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        return dfs(source,graph,visited,destination);
    }
}