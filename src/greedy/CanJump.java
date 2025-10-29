package greedy;

public class CanJump {

    /**
     * 尽可能到达最远位置（贪心）。
     * 如果能到达某个位置，那一定能到达它前面的所有位置。
     *
     */
    public boolean canJump(int[] nums){
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > k){
                return false;
            }
            k = Math.max(k, i+nums[i]);
        }
        return true;
    }
}
