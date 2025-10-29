package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermuteUnique {
    public List<List<Integer>> permuteUnique(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = Arrays.asList(new Integer[nums.length]);
        boolean[] used = new boolean[nums.length];
        Arrays.sort(nums);
        int start = 0;
        backTrack(ans, path, used, nums, start);
        return ans;
    }

    private void backTrack(List<List<Integer>> ans, List<Integer> path, boolean[] used, int[] nums, int idx) {
        if (idx == nums.length){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (nums[i] == nums[i-1] && !used[i-1])){
                return;
            }
            path.set(idx, nums[i]);
            used[i] = true;
            backTrack(ans, path, used, nums, idx+1);
            used[i] = false;
        }
    }
}
