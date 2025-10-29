package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum2 {
    public List<List<Integer>> combinationSum2(int[] candidates, int target){
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        int start = 0;
        backTrack(path, ans, candidates, start, target);
        return ans;
    }

    private void backTrack(List<Integer> path, List<List<Integer>> ans, int[] candidates, int start, int target) {
        if (target == 0){
            ans.add(new ArrayList<>(path));
        }

        for (int i = start; i < candidates.length; i++) {
            if (target - candidates[i] < 0){
                return;
            }
            if (i > start && candidates[i] == candidates[i-1]){
                return;
            }
            path.add(candidates[i]);
            backTrack(path, ans, candidates, i, target);
            path.remove(path.size()-1);
        }
    }
}
