package huisu;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public List<String> generateParenthesis(int n){
        List<String> ans = new ArrayList<>();
        char[] path = new char[2*n];
        dfs(0, 0, n, path, ans);
        return ans;
    }

    private void dfs(int l, int r, int n, char[] path, List<String> ans) {
        if (r == n){
            ans.add(new String(path));
            return;
        }

        if (l > n || r > n){
            return;
        }

        if (l < n){
            path[l + r] = '(';
            dfs(l+1, r, n, path, ans);
        }

        if (r < l){
            path[l+r] = ')';
            dfs(l, r+1, n, path, ans);
        }
    }


}
