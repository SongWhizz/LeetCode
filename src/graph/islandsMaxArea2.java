package graph;

public class islandsMaxArea2 {

    public int maxAreaOfIsland(int[][] grid){
        if (grid.length == 0 || grid[0].length == 0){
            return 0;
        }

        int res = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) res = Math.max(res, area(grid, i, j));
            }
        }
        return res;
    }

    private int area(int[][] grid, int i, int j) {
        if (!(0 <= i && i < grid.length && 0 <= j && j < grid[0].length)){
            return 0;
        }

        if (grid[i][j] != 1){
            return 0;
        }

        grid[i][j] = 2;

        return 1 + area(grid, i-1, j)
                 + area(grid, i+1, j)
                 + area(grid, i, j-1)
                 + area(grid, i, j+1);
    }
}
