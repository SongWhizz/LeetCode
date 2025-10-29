package huisu;

import java.util.ArrayList;
import java.util.List;

public class SegHuiWen {

    public List<List<String>> partition(String s){
        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();
        dfs(0, s, path, ans);
        return ans;
    }

    private void dfs(int begin, String s, List<String> path, List<List<String>> ans) {
        if (begin == s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int j=begin; j<s.length(); j++){
            if (isHuiWen(begin, j, s)){
                path.add(s.substring(begin, j+1));
                dfs(j+1, s, path, ans);
                path.remove(path.size()-1);
            }
        }
    }

    private boolean isHuiWen(int left, int right, String s) {
        while (left < right){
            if (s.charAt(left) != s.charAt(right)){
                return false;
            }
        }
        return true;
    }
}
