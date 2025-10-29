package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class MaxMatrix {

    public int largestRectangleArea(int[] heights){
        int n = heights.length;
        Deque<Integer> sk = new ArrayDeque<>();
        int[] left = new int[n];

        for (int i = 0; i < n; i++) {
            int temp = heights[i];
            while (!sk.isEmpty() && temp <= heights[sk.peek()]){
                sk.pop();
            }
            left[i] = sk.isEmpty() ? -1 : sk.peek();
            sk.push(i);
        }

        sk.clear();
        int[] right = new int[n];

        for (int i=n-1; i>=0; i--){
            int temp = heights[i];
            while (!sk.isEmpty() && temp <= heights[sk.peek()]){
                sk.pop();
            }
            right[i] = sk.isEmpty() ? n : sk.peek();
            sk.push(i);
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, heights[i] * (right[i] - left[i] - 1));
        }
        return ans;
    }
}
