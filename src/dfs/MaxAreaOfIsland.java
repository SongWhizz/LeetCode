package dfs;

public class MaxAreaOfIsland {

    private static final int DIRS[][] = {{0,-1},{0,1},{1,0},{-1,0}};

    public int maxAreaOfIsland(int[][] grid){
        int ans = 0;
        if (grid.length == 0 || grid == null){
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1'){
                    ans = Math.max(dfs(i, j, grid), ans);
                }
            }
        }
        return ans;
    }

    private int dfs(int i, int j, int[][] grid) {
        if (i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j]=='0' || grid[i][j]=='2'){
            return 0;
        }

        grid[i][j] = 2;

        int ans = 1;
        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            ans += dfs(x, y, grid);
        }
        return ans;
    }
}
