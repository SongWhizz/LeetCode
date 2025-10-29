package greedy;

public class CanJump2 {
    public int jump(int[] nums){
        int curRight = 0;
        int nextRight = 0;
        int step = 0;
        for (int i = 0; i < nums.length; i++) {
            nextRight = Math.max(nextRight, i+nums[i]);
            if (i == curRight){
                curRight = nextRight;
                step++;
            }
        }
        return step;
    }
}
