class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        List<List<Integer>> graph = new ArrayList<>();
        int[] res = new int[n];
        for(int i=0 ; i<n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<n ;j++){
                if(matrix[i][j] == 1){
                    graph.get(i).add(j);
                }
            }
        }
        for(int i=0 ; i<n ; i++){
            res[i] = graph.get(i).size();
        }
        return res;
    }
}