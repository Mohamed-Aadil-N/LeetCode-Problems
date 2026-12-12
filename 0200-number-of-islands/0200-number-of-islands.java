class Solution {
    public static void dfs(char[][] gride , int i , int j){
        if(i<0 || i>=gride.length || j<0 || j>=gride[0].length || gride[i][j] == '0'){
            return ;
        }
        gride[i][j] = '0';
            dfs(gride , i+1 ,j);
            dfs(gride , i , j+1);
            dfs(gride , i , j-1);
            dfs(gride , i-1 , j);
    }
    public int numIslands(char[][] grid) {
        int count = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<m ; j++){
                if(grid[i][j] == '1'){
                    dfs(grid ,i,j);
                    count++;
                }
            }
        }
        return count;
    }
}