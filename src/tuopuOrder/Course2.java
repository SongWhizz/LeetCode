package tuopuOrder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Course2 {

    public int[] findOrder(int numCourses, int[][] prerequisites){
        int[] inDegree = new int[numCourses];
        int[] ans = new int[numCourses];
        List<List<Integer>> adjClasses = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adjClasses.add(new ArrayList<>());
        }

        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int preCourse = prerequisite[1];
            inDegree[course]++;
            adjClasses.get(preCourse).add(course);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0){
                queue.add(i);
            }
        }

        int cnt = 0;
        while (!queue.isEmpty()){
            int course = queue.poll();
            inDegree[course]--;
            ans[cnt++] = course;
            List<Integer> nextCourses = adjClasses.get(course);
            for (Integer nextCourse : nextCourses) {
                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0){
                    queue.add(nextCourse);
                }
            }
        }
        if (cnt == numCourses){
            return ans;
        }
        return new int[0];
    }
}
