package backTrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Arrays.sort(candidates);
        backTrack(candidates, ans, path, 0, target);
        return ans;
    }

    private void backTrack(int[] candidates, List<List<Integer>> ans, List<Integer> path, int startIndex, int target) {
        if (target == 0){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = startIndex; i < candidates.length; i++) {
            if (candidates[i] > target){
                break;
            }
            path.add(candidates[i]);
            backTrack(candidates, ans, path, i, target-candidates[i]);
            path.remove(path.size()-1);
        }
    }

}
