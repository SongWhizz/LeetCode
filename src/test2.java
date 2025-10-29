import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class test2 {
    public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        int start = 0;
        Arrays.sort(candidates);
        backtrack(candidates, target, start, path, ans);
        return ans;
    }

    private void backtrack(int[] candidates, int target, int start, List<Integer> path, List<List<Integer>> ans) {
        if (target == 0){
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int i=start; i<candidates.length; i++){
            if (target - candidates[i] < 0){
                break;
            }
            path.add(candidates[i]);
            backtrack(candidates, target-candidates[i], i, path, ans);

            path.remove(path.size() - 1);
        }
    }
}
