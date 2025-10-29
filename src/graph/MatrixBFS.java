package graph;

import java.util.ArrayDeque;
import java.util.Queue;

public class MatrixBFS {

    public int[][] updateMatrix(int[][] mat){
        int[][] dirs = {{0,-1},{0,1},{1,0},{-1,0}};
        int m = mat.length;
        int n = mat[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0){
                    queue.add(new int[]{i, j});
                }else {
                    mat[i][j] = -1;
                }
            }
        };

        int step = 1;
        while (!queue.isEmpty()){
            int size = queue.size();
            while (size-->0) {
                int[] temp = queue.poll();
                int x = temp[0];
                int y = temp[1];

                for (int[] dir : dirs) {
                    int xx = x + dir[0];
                    int yy = y + dir[1];
                    if (xx < 0 || xx >= m || yy < 0 || yy >= n || mat[xx][yy] >= 0) {
                        continue;
                    }
                    mat[xx][yy] = step;
                    queue.add(new int[]{xx, yy});
                }
            }
            step++;
        }
        return mat;
    }
}
