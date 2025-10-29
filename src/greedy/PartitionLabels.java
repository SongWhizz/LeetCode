package greedy;

import java.util.ArrayList;
import java.util.List;

public class PartitionLabels {
    public List<Integer> partitionLabels(String s){
        char[] cArr = s.toCharArray();
        int n = s.length();
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[cArr[i]-'a'] = i;
        }
        List<Integer> ans = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < n; i++) {
            end = Math.max(end, pos[cArr[i]-'a']);
            if (end == i){
                ans.add(end-start+1);
                start = end + 1;
            }
        }
        return ans;
    }
}
