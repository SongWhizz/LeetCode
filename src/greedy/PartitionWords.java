package greedy;

import java.util.ArrayList;
import java.util.List;

public class PartitionWords {

    public List<Integer> partitionLabels(String s){

        char[] S = s.toCharArray();

        int n = s.length();
        List<Integer> ans = new ArrayList<>();
        int start = 0;
        int end = 0;
        int[] last = new int[26];
        for (int i = 0; i < n; i++) {
            last[S[i] - 'a'] = i;
        }

        for (int i = 0; i < n; i++) {
            end = Math.max(end, last[S[i] - 'a']);
            if (i == end){
                ans.add(end-start+1);
                start = end+1;
            }
        }
        return ans;
    }
}
