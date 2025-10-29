package bfs;

import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestPathBinaryMatrix {
    private static final int DIRS[][] = {{0,1},{0,-1},{-1,0},{1,0},{1,1},{-1,1},{-1,-1},{1,-1}};
    public int shortestPathBinaryMatrix(int[][] grid){
        if (grid[0][0] != 0){
            return -1;
        }
        int m = grid.length;
        int n = grid[0].length;
        int[][] vis = new int[m][n];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{0, 0, 1});
        vis[0][0]=1;
        while (!queue.isEmpty()){
            int[] temp = queue.poll();
            int x = temp[0];
            int y = temp[1];
            int dist = temp[2];
            if (x==m-1 && y==n-1){
                return dist;
            }
            for (int[] dir : DIRS) {
                int xx = x + dir[0];
                int yy = y + dir[1];
                if (xx>=0 && xx<m && yy>=0 && yy<n && vis[xx][yy]!=1 && grid[xx][yy]==0){
                    queue.add(new int[]{xx, yy, dist+1});
                    vis[xx][yy] = 1;
                }
            }
        }
        return -1;
    }
}
