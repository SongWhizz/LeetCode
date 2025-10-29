package bfs;

import java.util.ArrayDeque;
import java.util.Queue;

public class NearestExit {
    private static final int[][] DIRS = {{0,-1},{0,1},{1,0},{-1,0}};
    public int nearestExit(char[][] maze, int[] entrance){
        int m = maze.length;
        int n = maze[0].length;
        int[][] vis = new int[m][n];
        Queue<int[]> queue = new ArrayDeque<>();
        vis[entrance[0]][entrance[1]] = 1;
        queue.add(new int[]{entrance[0], entrance[1], 0});
        while (!queue.isEmpty()){
            int[] temp = queue.poll();
            int x = temp[0];
            int y = temp[1];
            int dist = temp[2];


            if (!(x == entrance[0] && y == entrance[1]) && (x == 0 || x == m-1 || y == 0 || y == n-1)){
                return dist;
            }

            for (int[] dir : DIRS) {
                int xx = x + dir[0];
                int yy = y + dir[1];

                if (xx>=0 && xx<m && yy>=0 && yy<n && vis[xx][yy]!=1 && maze[xx][yy]!='+'){
                    vis[xx][yy] = 1;
                    queue.add(new int[]{xx, yy, dist+1});
                }
            }
        }
        return -1;
    }
}
