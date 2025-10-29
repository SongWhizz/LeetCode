package graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class CanFinish {
    public boolean canFinish(int numCourses, int[][] prerequisites){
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
        for (int i = 0; i < numCourses; i++) {
            if (colors[i] == 0 && dfs(i, g, colors)){
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int x, List<Integer>[] g, int[] colors) {
        colors[x] = 1;
        for (Integer next : g[x]) {
            if (colors[next] == 1 || colors[next] == 0 && dfs(next, g, colors)){
                return true;
            }
        }
        colors[x] = 2;
        return false;
    }
}
