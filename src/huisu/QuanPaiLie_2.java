package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuanPaiLie_2 {

    public List<List<Integer>> permuteUnique(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        Arrays.sort(nums);
        int start = 0;
        dfs(nums, ans, path, start, used);
        return ans;
    }

    private void dfs(int[] nums, List<List<Integer>> ans, List<Integer> path, int start, boolean[] used) {
        if (start == nums.length){
            ans.add(new ArrayList<Integer>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i>0 && nums[i]==nums[i-1] && !used[i-1])){
                continue;
            }

            path.add(nums[i]);
            used[i] = true;

            dfs(nums, ans, path, start+1, used);

            used[i] = false;
            path.remove(start);
        }
    }
}
