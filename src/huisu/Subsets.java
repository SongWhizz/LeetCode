package huisu;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    public List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backTrack(ans, path, nums, 0);
        return ans;
    }

    private void backTrack(List<List<Integer>> ans, List<Integer> path, int[] nums, int idx) {
        ans.add(new ArrayList<>(path));
        for (int i = idx; i < nums.length; i++) {
            path.add(nums[i]);
            backTrack(ans, path, nums, i+1);
            path.remove(path.size()-1);
        }
    }


}
