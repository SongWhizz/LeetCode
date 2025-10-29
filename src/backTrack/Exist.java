package backTrack;

public class Exist {
    public boolean exist(char[][] board, String word){
        int m = board.length;
        int n = board[0].length;
        boolean[][] vis = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean flag = dfs(i, j, board, word, vis, 0);
                if (flag){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int i, int j, char[][] board, String word, boolean[][] vis, int k) {
        if (board[i][j] != word.charAt(k)){
            return false;
        } else if (k == word.length() - 1) {
            return true;
        }
        vis[i][j] = true;
        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
        boolean res = false;
        for (int[] dir : dirs) {
            int x = i + dir[0];
            int y = j + dir[1];
            if (x>=0 && x<board.length && y>=0 && y<board[0].length){
                if (!vis[x][y]){
                    boolean flag = dfs(x, y, board, word, vis, k+1);
                    if (flag){
                        res = true;
                        break;
                    }
                }
            }
        }
        vis[i][j] = false;
        return res;
    }
}
