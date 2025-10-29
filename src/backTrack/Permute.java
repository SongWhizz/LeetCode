package backTrack;

import java.util.ArrayList;
import java.util.List;

public class Permute {
    public List<List<Integer>> permute(int[] nums){
        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        boolean[] vis = new boolean[len];
        backTrack(nums, ans, path, vis, len);
        return ans;
    }

    private void backTrack(int[] nums, List<List<Integer>> ans, List<Integer> path, boolean[] vis, int n) {
        if (path.size() == n){
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < n; i++) {
            if (!vis[i]){
                path.add(nums[i]);
                vis[i] = true;
                backTrack(nums, ans, path, vis, n);
                vis[i] = false;
                path.remove(path.size()-1);
            }
        }
    }
}
