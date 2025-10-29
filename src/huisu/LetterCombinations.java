package huisu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombinations {
    public List<String> letterCombinations(String digits){
        List<String> combinations = new ArrayList<>();
        if (digits.length() == 0){
            return combinations;
        }

        Map<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");
        backTrack(combinations, phoneMap, digits, 0, new StringBuffer());
        return combinations;
    }

    private void backTrack(List<String> combinations, Map<Character, String> phoneMap, String digits, int idx, StringBuffer combination) {
        if (idx == digits.length()){
            combinations.add(combination.toString());
            return;
        }else {
            char digit = digits.charAt(idx);
            String characters = phoneMap.get(digit);
            for (int i = 0; i < characters.length(); i++) {
                combination.append(characters.charAt(i));
                backTrack(combinations, phoneMap, digits, idx+1, combination);
                combination.deleteCharAt(idx);
            }
        }
    }
}
