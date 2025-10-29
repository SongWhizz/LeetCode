package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ZuHeSum_2 {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> path = new ArrayList<>();
        Arrays.sort(candidates);
        int start = 0;
        List<List<Integer>> res = new ArrayList<>();
        backTrack(path, candidates, target, res, start);
        return res;
    }

    private void backTrack(List<Integer> path, int[] candidates, int target, List<List<Integer>> res, int start) {
        // 子集和等于 target 时，记录解
        if (target == 0){
            res.add(new ArrayList<>(path));
            return;
        }

        // 剪枝2：从start开始遍历，避免产生重复子集
        for (int i = start; i < candidates.length; i++) {
            // 剪枝一：若子集和超过 target ，则直接结束循环
            // 这是因为数组已排序，后边元素更大，子集和一定超过 target
            if (target - candidates[i] < 0){
                break;
            }
            path.add(candidates[i]);
            // 进行下一轮选择
            backTrack(path, candidates, target-candidates[i], res, i);
            // 回退：撤销选择，恢复到之前的状态
            path.remove(path.size() - 1);
        }
    }
}
