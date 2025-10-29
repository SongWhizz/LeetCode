package dp;

public class ClimbStairs {
    public int climbStairs(int n){
        int[] memo = new int[n+1];
        return dfs(memo, n);
    }

    private int dfs(int[] memo, int i) {
        if (i <= 1){
            return 1;
        }

        if (memo[i] != 0){
            return memo[i];
        }

        return memo[i] = dfs(memo, i-1) + dfs(memo, i-2);
    }

    // 大红枣酸奶、每日坚果、芝士软欧、无籽麒麟瓜、桂福记蜜瓜薯片
    // 大红枣酸奶、无籽麒麟瓜、芝士软欧、龙眼、上好佳洋葱圈
}
