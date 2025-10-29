package graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class FindOrder {
    public int[] findOrder(int numCourses, int[][] prerequisites){
        List<Integer>[] g = new ArrayList[numCourses];
        for (int i = 0; i < numCourses; i++) {
            g[i] = new ArrayList<>();
        }
        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int preCourse = prerequisite[1];
            g[preCourse].add(course);
        }
        int[] colors = new int[numCourses];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < numCourses; i++) {
            if (colors[i] == 0 && dfs(i, g, colors, stack)){
                return new int[0];
            }
        }
        int[] res = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            res[i] = stack.pop();
        }
        return res;
    }

    private boolean dfs(int x, List<Integer>[] g, int[] colors, Stack<Integer> stack) {
        colors[x] = 1;
        for (Integer next : g[x]) {
            if (colors[next] == 1 || colors[next] == 0 && dfs(next, g, colors, stack)){
                return true;
            }
        }
        colors[x] = 2;
        stack.push(x);
        return false;
    }
}
