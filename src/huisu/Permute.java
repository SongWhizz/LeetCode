package huisu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class Permute {
    public List<List<Integer>> permute(int[] nums){
        int len = nums.length;
        List<Integer> path = Arrays.asList(new Integer[len]);
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] used = new boolean[len];
        backTrack(path, ans, used, 0, nums);
        return ans;
    }

    private void backTrack(List<Integer> path, List<List<Integer>> ans, boolean[] used, int idx, int[] nums) {
        if (idx == nums.length){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!used[i]){
                path.set(i, nums[i]);
                used[i] = true;
                backTrack(path, ans, used, i+1, nums);
                used[i] = false;
            }
        }
    }


}
