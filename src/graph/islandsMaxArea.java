package graph;

public class islandsMaxArea {

    private static final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}}; // 左右上下

    public int maxAreaOfIsland(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] > 0){
                    ans = Math.max(ans, dfs(i, j, grid));
                }
            }
        }
        return ans;
    }

    private int dfs(int i, int j, int[][] grid) {
        int area = 1;
        grid[i][j] = 0;
        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            if (0 <= x && x < grid.length && 0 <= y && y < grid[x].length && grid[x][y] > 0){
                area += dfs(x, y, grid);
            }
        }
        return area;
    }

}
