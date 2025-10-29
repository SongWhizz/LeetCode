package bfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class SnakeAndLadders {
    public int snakeAndLadders(int[][] board){
        int n = board.length;
        boolean[] vis = new boolean[n*n+1];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{1, 0});
        while (!queue.isEmpty()){
            int[] tmp = queue.poll();
            int x = tmp[0];
            int step = tmp[1];
            for (int i = 1; i <= 6; i++) {
                int nxt = x+i;
                if (nxt > n*n){
                    break;
                }
                int[] rc = id2rc(nxt, n);
                if (board[rc[0]][rc[1]] > 0){
                    nxt = board[rc[0]][rc[1]];
                }
                if (nxt == n*n){
                    return step+1;
                }
                if (!vis[nxt]){
                    vis[nxt] = true;
                    queue.offer(new int[]{nxt, step+1});
                }
            }
        }
        return -1;
    }

    private int[] id2rc(int id, int n) {
        int r = (id-1)/n, c = (id-1)%n;
        if (r%2 == 1){
            c = n-1-c;
        }
        return new int[]{n-r-1, c};
    }
}
