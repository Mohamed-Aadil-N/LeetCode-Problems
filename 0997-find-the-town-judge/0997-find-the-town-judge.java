class Solution {
    public int findJudge(int n, int[][] trust) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] trustedBy = new int[n + 1];
        for(int i=0 ; i<=n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] t : trust){
            int u = t[0];
            int v = t[1];

            graph.get(u).add(v);
            trustedBy[v]++;
        }
        for(int i=1 ; i<=n ; i++){
            if(graph.get(i).isEmpty() && trustedBy[i] == n - 1){
                return i;
            }
        }
        return -1;
    }
}