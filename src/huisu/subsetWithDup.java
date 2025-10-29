package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class subsetWithDup {
    public List<List<Integer>> subsetWithDup(int[] nums){
        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        backTrack(0, len, nums, ans, new ArrayList<Integer>());
        return ans;
    }

    private void backTrack(int idx, int len, int[] nums, List<List<Integer>> ans, ArrayList<Integer> path) {
        ans.add(new ArrayList<>(path));
        for (int i = idx; i < len; i++) {
            if (i>idx && nums[i] == nums[i-1]){
                continue;
            }

            path.add(nums[i]);
            backTrack(i+1, len, nums, ans, path);
            path.remove(path.size()-1);
        }
    }
}
