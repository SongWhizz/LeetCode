package huisu;

import java.util.*;

public class QuanPaiLie {

    public List<List<Integer>> permute(int[] nums){
        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        if (len == 0){
            return ans;
        }

        boolean[] used = new boolean[len];
        Deque<Integer> path = new ArrayDeque<>(len);
        dfs(nums, len, 0, path, used, ans);
        return ans;
    }

    private void dfs(int[] nums, int len, int depth,
                     Deque<Integer> path, boolean[] used,
                     List<List<Integer>> ans) {
        if (depth == len){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < len; i++) {
            if (!used[i]){
                used[i] = true;
                path.addLast(nums[i]);

                dfs(nums, len, depth+1, path, used, ans);

                used[i] = false;
                path.removeLast();
            }
        }
    }
}
