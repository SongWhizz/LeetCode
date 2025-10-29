package dp;

import java.util.ArrayList;
import java.util.List;

public class YangHuiTriangle {
    public List<List<Integer>> generate(int numRows){

        List<List<Integer>> ans = new ArrayList<>();
        ans.add(List.of(1));
        // 执行完以上两行代码之后，ans这个列表就变成为：[ [1] ]


        for (int i = 1; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            row.add(1);
            for (int j = 1; j < i; j++) {
                row.add(ans.get(i-1).get(j-1) + ans.get(i-1).get(j));
            }
            row.add(1);
            ans.add(row);
        }
        return ans;
    }
}
