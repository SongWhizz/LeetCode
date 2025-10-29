package slidingWindow;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaxSlidingWindow {
    public int[] maxSlidingWindow(int[] nums, int k){
        int n = nums.length;
        int[] res = new int[n-k+1];
        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {
            while (!queue.isEmpty() && nums[queue.getLast()] < nums[i]){
                queue.pollLast();
            }
            queue.add(i);

            int left = i-k+1;
            if (queue.getFirst() < left){
                queue.pollFirst();
            }

            if (left >= 0){
                res[left] = nums[queue.getFirst()];
            }
        }
        return res;
    }
}
