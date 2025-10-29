package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DailyTemperature {
    public int[] dailyTemperatures(int[] temperatures){
        Deque<Integer> stack = new LinkedList<>();
        int[] ans = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int temp = temperatures[i];
            while (!stack.isEmpty() && temp > temperatures[stack.peek()]){
                int j = stack.pop();
                ans[i] = i-j;
            }
            stack.push(i);
        }
        return ans;
    }
}
