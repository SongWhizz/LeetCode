package dfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PondSizes {
    private static final int DIRS[][] = {{0,-1},{0,1},{1,0},{-1,0},{-1,1},{1,1},{1,-1},{-1,-1}};
    public int[] pondSizes(int[][] land){
        int m =land.length;
        int n = land[0].length;

        List<Integer> sizeLists = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0){
                    int res = dfs(land, i, j);
                    sizeLists.add(res);
                }
            }
        }

        int[] res = new int[sizeLists.size()];
        for (int i = 0; i < sizeLists.size(); i++) {
            res[i] = sizeLists.get(i);
        }
        Arrays.sort(res);
        return res;
    }

    private int dfs(int[][] land, int i, int j) {
        if (i<0 || i>=land.length || j<0 || j>=land[0].length || land[i][j]!=0){
            return 0;
        }

        land[i][j] = 1;
        int size = 1;


        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            size += dfs(land, x, y);
        }
        return size;
    }
}
