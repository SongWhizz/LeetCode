package backTrack;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinations {
    private static final String[] MAPPING = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public List<String> letterCombinations(String digits){
        List<String> ans = new ArrayList<>();
        int n = digits.length();
        if (n == 0){
            return List.of();
        }
        char[] path = new char[n];
        dfs(ans, path, 0, digits.toCharArray());
        return ans;
    }

    private void dfs(List<String> ans, char[] path, int i, char[] digits) {
        if (i == digits.length){
            ans.add(new String(path));
            return;
        }
        String letters = MAPPING[digits[i]-'0'];
        for (char c : letters.toCharArray()) {
            path[i] = c;
            dfs(ans, path, i+1, digits);
        }
    }
}
