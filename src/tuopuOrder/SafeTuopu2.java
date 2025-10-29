package tuopuOrder;

import java.util.ArrayList;
import java.util.List;

public class SafeTuopu2 {

    public List<Integer> eventualSafeNodes(int[][] graph){
        int n = graph.length;
        int[] color = new int[n];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (safe(graph, color, i)){
                ans.add(i);
            }
        }
        return ans;
    }

    private boolean safe(int[][] graph, int[] color, int i) {
        if (color[i] > 0){
            return color[i] == 2;
        }
        color[i] = 1;
        for (int next : graph[i]) {
            if (!safe(graph, color, next)){
                return false;
            }
        }
        color[i] = 2;
        return true;
    }
}
