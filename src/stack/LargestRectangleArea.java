package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class LargestRectangleArea {
    public int largestRectangleArea(int[] heights){
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] left = new int[n];
        for (int i = 0; i < n; i++) {
            int temp = heights[i];
            while (!stack.isEmpty() && temp<stack.peek()){
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();
        int[] right = new int[n];
        for (int i=n-1; i>=0; i--){
            int temp = heights[i];
            while (!stack.isEmpty() && temp<stack.peek()){
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, heights[i]*(right[i]-left[i]-1));
        }
        return ans;
    }
}
