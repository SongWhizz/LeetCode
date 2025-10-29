package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class FinalPrices {
    public int[] finalPrices(int[] prices){
        int n = prices.length;
        int[] ans = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && prices[stack.peek()] >= prices[i]){
                int j = stack.pop();
                ans[j] = prices[j] - prices[i];
            }
            stack.push(i);
        }
        while (!stack.isEmpty()){
            int j = stack.pop();
            ans[j] = prices[j];
        }
        return ans;
    }
}
