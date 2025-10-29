package backTrack;

import java.util.ArrayList;
import java.util.List;

public class Combine {
    public List<List<Integer>> combine(int n, int k){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backTrack(ans, path, n, k, 1);
        return ans;
    }

    private void backTrack(List<List<Integer>> ans, List<Integer> path, int n, int k, int startIndex) {
        if (path.size() == k){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i=startIndex; i<=n-(k-path.size())+1; i++){
            path.add(i);
            backTrack(ans, path, n, k, i);
            path.remove(path.size()-1);
        }
    }
}
