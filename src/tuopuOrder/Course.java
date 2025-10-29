package tuopuOrder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Course {

    public boolean canFinish(int numCourses, int[][] prerequisites){
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adjList.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int preCourse = prerequisite[1];
            adjList.get(preCourse).add(course);
            inDegree[course]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0){
                queue.add(i);
            }
        }

        int cnt = 0;
        while (!queue.isEmpty()){
            int selectCourse = queue.poll();

            cnt++;
            List<Integer> nextCourses = adjList.get(selectCourse);
            for (Integer nextCourse : nextCourses) {
                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0){
                    queue.add(nextCourse);
                }
            }
        }
        return cnt == numCourses;
    }
}
