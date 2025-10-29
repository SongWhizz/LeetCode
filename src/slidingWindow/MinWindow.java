package slidingWindow;

public class MinWindow {
    public String minWindow(String s, String t){
        char[] cntS = new char[128];
        char[] cntT = new char[128];

        for (char c : t.toCharArray()) {
            cntT[c]++;
        }

        char[] S = s.toCharArray();
        int m = s.length();
        int ansLeft = -1, ansRight = m;
        int left = 0;
        for (int right = 0; right < S.length; right++) {
            cntS[S[right]]++;
            while (isCover(cntS, cntT)){
                if (right - left < ansRight - ansLeft){
                    ansRight = right;
                    ansLeft = left;
                }
                cntS[S[left]]--;
                left++;
            }
        }
        return ansLeft < 0 ? "" : s.substring(ansLeft, ansRight+1);
    }

    // char[] cntS = new char[128];
    // char[] cntT = new char[128];
    private boolean isCover(char[] cntS, char[] cntT) {
        for (int i='A'; i<='Z'; i++){
            if (cntS[i] < cntT[i]){
                return false;
            }
        }

        for (int i='a'; i<'z'; i++){
            if (cntS[i] < cntT[i]){
                return false;
            }
        }
        return true;
    }
}
