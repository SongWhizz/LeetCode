package huisu;

import java.util.ArrayList;
import java.util.List;

public class ZiJi {

    public List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0, nums, res, new ArrayList<>());
        return res;
    }

    private void backtrack(int index, int[] nums, List<List<Integer>> res, ArrayList<Integer> temp) {
        res.add(new ArrayList<>(temp));
        for (int j = index; j < nums.length; j++){
            temp.add(nums[j]);
            backtrack(j+1, nums, res, temp);
            temp.remove(temp.size() - 1);
        }
    }
}
