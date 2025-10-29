package graph;

import java.util.ArrayDeque;
import java.util.Queue;

public class OrangeRottingBFS {

    public int orangeRotting(int[][] grid){
        int[][] dirs = {{0,-1},{0,1},{1,0},{-1,0}};
        int cnt = 0; // 新鲜橘子
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1){
                    cnt++;
                } else if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
            }
        }

        int round = 0;
        while (!queue.isEmpty() && cnt>0){
            round++;
            int size = queue.size();
            while (size-->0){
                int[] temp = queue.poll();
                int x = temp[0];
                int y = temp[1];
                for (int[] dir : dirs) {
                    int xx = x + dir[0];
                    int yy = y + dir[1];
                    if (xx>=0 && xx<m && yy>=0 && yy<n && grid[xx][yy] == 1){
                        grid[xx][yy] =2;
                        cnt--;
                        queue.add(new int[]{xx, yy});
                    }
                }
            }
        }
        if (cnt > 0){
            return -1;
        }else {
            return round;
        }
    }
}
