package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        int start = 0;
        backTrack(candidates, path, ans, target, start);
        return ans;
    }

    private void backTrack(int[] candidates, List<Integer> path, List<List<Integer>> ans, int target, int start) {
        if (target == 0){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (target - candidates[i] < 0) {
                return;
            }
            path.add(candidates[i]);
            backTrack(candidates, path, ans, target, i);
            path.remove(path.size()-1);
        }
    }
}
