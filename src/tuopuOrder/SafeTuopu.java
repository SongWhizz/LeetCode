package tuopuOrder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class SafeTuopu {

    public List<Integer> eventualSafeNodes(int[][] graph){

        int n = graph.length;
        List<List<Integer>> reverseGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            reverseGraph.add(new ArrayList<>());
        }

        int[] inDegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int y : graph[i]) {
                reverseGraph.get(y).add(i);
            }
            inDegree[i] = graph[i].length;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0){
                queue.add(i);
            }
        }

        while (!queue.isEmpty()){
            int pre = queue.poll();
            for (Integer next : reverseGraph.get(pre)) {
                if (--inDegree[next] == 0){
                    queue.add(next);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0){
                ans.add(i);
            }
        }
        return ans;
    }
}
