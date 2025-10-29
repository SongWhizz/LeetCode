package huisu;

import java.util.ArrayList;
import java.util.List;

public class Partition {
    public List<List<String>> partiton(String s){
        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();
        dfs(s, 0, path, ans);
        return ans;
    }

    private void dfs(String s, int begin, List<String> path, List<List<String>> ans) {
        if (begin == s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int i = begin; i < s.length(); i++) {
            if (isHuiwen(begin,i, s)){
                path.add(s.substring(begin, i+1));
                dfs(s, i+1, path, ans);
                path.remove(path.size()-1);
            }
        }
    }

    private boolean isHuiwen(int l, int r, String s) {
        while (l<r){
            if (s.charAt(l++) != s.charAt(r--)){
                return false;
            }
        }
        return true;
    }
}
