package bfs;

import java.util.ArrayDeque;
import java.util.Queue;

public class MaxDistance {
    private static final int[][] DIRS = {{0,-1},{0,1},{1,0},{-1,0}};
    public int maxDistance(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1){
                    queue.add(new int[]{i, j});
                }
            }
        }

        if (queue.size() == 0 || queue.size() == m*n){
            return -1;
        }

        int dist = -1;
        while (!queue.isEmpty()){
            dist++;
            int size = queue.size();
            while (size-- > 0){
                int[] temp = queue.poll();
                int x = temp[0];
                int y = temp[1];
                for (int[] dir : DIRS) {
                    int xx = x + dir[0];
                    int yy = y + dir[1];
                    if (xx<0 || xx>=m || yy<0 || yy>=n || grid[xx][yy]!=0){
                        continue;
                    }
                    grid[xx][yy] = 2;
                    queue.add(new int[]{xx, yy});
                }
            }
        }
        return dist;
    }
}
