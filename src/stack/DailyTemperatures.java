package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures){
        int n = temperatures.length;
        int[] ans = new int[n];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!queue.isEmpty() && temperatures[queue.peek()]<temperatures[i]){
                int j = queue.pop();
                ans[j] = i-j;
            }
            queue.push(i);
        }
        return ans;
    }
}
