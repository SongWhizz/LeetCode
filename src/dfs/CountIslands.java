package dfs;

public class CountIslands {

    private static final int DIRS[][] = {{0,-1},{0,1},{1,0},{-1,0}};

    public int countIslands(int[][] grid, int k){
        int cnt = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] > 0 && dfs(grid, i, j) % k == 0){
                    cnt++;
                }
            }
        }
        return cnt;
    }

    private int dfs(int[][] grid, int i, int j) {
        if (i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j]==0){
            return 0;
        }

        int sum = 0;
        sum += grid[i][j];
        grid[i][j] = 0;

        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            sum += dfs(grid, x, y);
        }
        return sum;
    }
}
