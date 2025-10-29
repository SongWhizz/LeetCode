package multiDP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinimumTotal {
    public int minimumTotal(List<List<Integer>> triangle){
        List<List<Integer>> ans = new ArrayList<>();
        int n = triangle.size();
        int[][] memo = new int[n][n];
        for (int[] arr : memo) {
            Arrays.fill(arr, Integer.MIN_VALUE);
        }
        return dfs(0, 0, memo, triangle);
    }

    private int dfs(int i, int j, int[][] memo, List<List<Integer>> triangle) {
        if (i == triangle.size()-1){
            return triangle.get(i).get(j);
        }

        if (memo[i][j] != Integer.MIN_VALUE){
            return memo[i][j];
        }

        return memo[i][j] = Math.min(dfs(i+1, j, memo, triangle),
                dfs(i+1, j+1, memo, triangle)) + triangle.get(i).get(j);
    }
}
