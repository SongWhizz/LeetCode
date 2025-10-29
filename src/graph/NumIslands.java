package graph;

public class NumIslands {
    private static int[][] DIRS = {{-1,0}, {1,0}, {0,-1}, {0,1}};
    public int numIslands(char[][] grid){
        if (grid == null || grid.length == 0){
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1'){
                    dfs(grid, i, j);
                    ans++;
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] grid, int i, int j) {
        if (i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j] != 1){
            return;
        }

        grid[i][j] = '0';
        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            dfs(grid, x, y);
        }
    }

}
