package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ZuHeSum_3 {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Arrays.sort(candidates);
        int start = 0;
        dfs(candidates, path, target, res, start);
        return res;
    }

    private void dfs(int[] candidates, List<Integer> path, int target, List<List<Integer>> res, int idx) {
        // 子集和等于 target 时，记录解
        if (target == 0){
            res.add(new ArrayList<>(path));
            return;
        }

        // 遍历所有选择
        // 剪枝二：从 start 开始遍历，避免生成重复子集
        // 剪枝三：从 start 开始遍历，避免重复选择同一元素
        for (int i = idx; i < candidates.length; i++) {
            // 剪枝一：若子集和超过 target，则直接结束循环
            // 这是因为数组已排序，后边元素更大，子集和一定超过 target
            if (target - candidates[i] < 0) {
                break;
            }

            // 剪枝四：如果该元素与左边元素相等，说明该搜索分支重复，直接跳过
            if (i > idx && candidates[i] == candidates[i-1]){
                continue;
            }

            // 尝试：做出选择，更新 target, start
            path.add(candidates[i]);

            // 进行下一轮选择
            dfs(candidates, path, target-candidates[i], res, i+1);

            path.remove(path.size()-1);
        }

    }

}
