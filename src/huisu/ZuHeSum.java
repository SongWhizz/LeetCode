package huisu;

import java.util.ArrayList;
import java.util.List;

public class ZuHeSum {

    public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> combine = new ArrayList<>();
        dfs(candidates, target, ans, combine, 0);
        return ans;
    }

    private void dfs(int[] candidates, int target, List<List<Integer>> ans, List<Integer> combine, int idx) {
        // candidates数组被全部用完
        if (idx == candidates.length){
            return;
        }

        if (target == 0){
            ans.add(new ArrayList<>(combine));
            return;
        }

        // 直接跳过
        dfs(candidates, target, ans, combine, idx+1);
        // 选择当前数
        if (target - candidates[idx] >= 0){
            combine.add(candidates[idx]);
            dfs(candidates, target - candidates[idx], ans, combine, idx);
            combine.remove(combine.size()-1);
        }
    }
}
