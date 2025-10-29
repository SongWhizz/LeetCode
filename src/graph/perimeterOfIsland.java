package graph;

public class perimeterOfIsland {

    public int islandPerimeter(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1){
                    ans = dfs(grid, i, j);
                }
            }
        }
        return ans;
    }

    private int dfs(int[][] grid, int i, int j) {
        if (!(i>=0 && i < grid.length && j >= 0 && j < grid.length)){
            return 1;
        }

        if (grid[i][j] == 0){
            return 1;
        }

        if (grid[i][j] == 2){
            return 0;
        }

        grid[i][j] = 2;
        int res = 0;

        return res + dfs(grid, i, j-1)
                   + dfs(grid, i, j+1)
                   + dfs(grid, i-1, j)
                   + dfs(grid, i+1, j);
    }
}
