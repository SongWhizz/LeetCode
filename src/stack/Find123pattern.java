package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Find123pattern {
    public boolean find123pattern(int[] nums){
        int n = nums.length;
        if (n < 3){
            return false;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        int k = Integer.MIN_VALUE;
        for (int i=n-1; i>=0; i--){
           if (nums[i] < k){
               return true;
           }
            while (!stack.isEmpty() && nums[i]>stack.peek()){
                k = Math.min(k, stack.pop());
            }
            stack.push(nums[i]);
        }
        return false;
    }
}
