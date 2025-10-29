package stack;

import java.util.*;

public class NextGreaterElement {
    public int[] nextGreaterElement(int[] nums1, int[] nums2){
        int n = nums1.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        Map<Integer, Integer> idx = new HashMap<>(n, 1);
        for (int i = 0; i < n; i++) {
            idx.put(nums1[i], i);
        }
        n = nums2.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums2[i] > stack.peek()){
                int num = stack.pop();
                int index = idx.get(num);
                ans[index] = nums2[i];
            }
            if (idx.containsKey(nums2[i])){
                stack.push(nums2[i]);
            }
        }
        return ans;
    }
}
