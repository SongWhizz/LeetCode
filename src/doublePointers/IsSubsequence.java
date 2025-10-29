package doublePointers;

public class IsSubsequence {
    public boolean isSubsequence(String s, String t){
        if (s.isEmpty()){
            return true;
        }

        int left = 0;
        for (int i = 0; i < t.length(); i++) {
            if (left == s.length()){
                return true;
            }
            if (s.charAt(left) == t.charAt(i)){
                left++;
            }
        }
        return false;
    }
}
