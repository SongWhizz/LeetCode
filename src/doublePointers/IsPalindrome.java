package doublePointers;

public class IsPalindrome {
    public boolean isPalindrome(String s){
        StringBuffer sBuffer = new StringBuffer();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isLetterOrDigit(ch)){
                sBuffer.append(Character.toLowerCase(ch));
            }
        }

        int left = 0, right = sBuffer.length()-1;
        while (left < right){
            if (sBuffer.charAt(left) != sBuffer.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
