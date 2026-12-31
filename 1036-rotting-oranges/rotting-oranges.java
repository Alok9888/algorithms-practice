class Solution {
    public int orangesRotting(int[][] grid) {
        return bfs(grid);
    }

    private int bfs(int[][] grid){
        int minutes = 0;
        int n = grid.length, m = grid[0].length;
        
        Queue<int[]> que = new LinkedList<>();

        //Initialize queue (rotten oranges)
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 2){
                    que.offer(new int[] {i, j});
                }
            }
        }

        while(!que.isEmpty()){

            int levelSize = que.size();

            //Determines if any rot even happened in current minute
            boolean rot_happened = false;

            //Level traversal
            for(int i=0; i<levelSize; i++){
                int curr[] = que.poll();

                int col_ahead = curr[1] + 1;
                int col_prev = curr[1] - 1;
                int col = curr[1];

                int row_below = curr[0] + 1;
                int row_above = curr[0] - 1;
                int row = curr[0];

                if(col_ahead < m && grid[row][col_ahead] == 1){
                    grid[row][col_ahead] = 2;
                    rot_happened = true;
                    que.offer(new int[]{row, col_ahead});
                }
                if(col_prev >= 0 && grid[row][col_prev] == 1){
                    grid[row][col_prev] = 2;
                    rot_happened = true;
                    que.offer(new int[]{row, col_prev});
                }
                if(row_below < n && grid[row_below][col] == 1){
                    grid[row_below][col] = 2;
                    rot_happened = true;
                    que.offer(new int[]{row_below, col});
                }
                if(row_above >= 0 && grid[row_above][col] == 1){
                    grid[row_above][col] = 2;
                    rot_happened = true;
                    que.offer(new int[]{row_above, col});
                }
            }

            if(rot_happened)minutes++;
            else break;
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    return -1;
                }
            }
        }

        return minutes;
    }
}