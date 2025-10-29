package dfs;

public class NumIslands {

    private static final int[][] DIRS = {{0,-1},{0,1},{1,0},{-1,0}};
    public int numIsLands(char[][] grid){
        if (grid == null || grid.length == 0){
            return 0;
        }

        int m = grid.length;
        int n = grid[0].length;
        int cnt = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1'){
                    cnt++;
                    dfs(grid, i, j);
                }
            }
        }
        return cnt;
    }

    private void dfs(char[][] grid, int i, int j) {
        if (i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j]=='0' || grid[i][j]=='2'){
            return;
        }

        grid[i][j] = '2';

        for (int[] dir : DIRS) {
            int xx = i + dir[0];
            int yy = j + dir[1];
            if (0<=xx && xx<grid.length && 0<=yy && yy<grid[0].length && grid[xx][yy]=='1'){
                dfs(grid, xx, yy);
            }
        }
    }
}
