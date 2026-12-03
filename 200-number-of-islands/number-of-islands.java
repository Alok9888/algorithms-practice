class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int ans = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if((grid[i][j] - '0') == 1 && visited[i][j] == false){
                    dfs(grid, i, j, visited);
                    ans++;
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] grid, int sr, int sc, boolean[][] visited){
        if(sr < 0 || sr >= grid.length || sc < 0 || sc >= grid[0].length) return;

        if((grid[sr][sc] - '0') == 0 || visited[sr][sc] == true) return;

        visited[sr][sc] = true;

        dfs(grid, sr+1, sc, visited);
        dfs(grid, sr-1, sc, visited);
        dfs(grid, sr, sc+1, visited);
        dfs(grid, sr, sc-1, visited);
    }
}