package huisu;

public class SearchWord {
    public boolean exist(char[][] board, String word){
        int m = board.length;
        int n = board[0].length;
        boolean[][] vis = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean flag = check(i, j, vis, board, word, 0);
                if (flag){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean check(int i, int j, boolean[][] vis, char[][] board, String word, int k) {
        if (board[i][j] != word.charAt(k)) {
            return false;
        } else if (k == word.length() - 1) {
            return true;
        }
        vis[i][j] = true;
        boolean res = false;
        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
        for (int[] dir : dirs) {
            int nx = i + dir[0];
            int ny = j + dir[1];
            if (nx >= 0 && nx < board.length && ny >= 0 && ny < board[0].length) {
                if (!vis[nx][ny]) {
                    boolean flag = check(nx, ny, vis, board, word, k + 1);
                    if (flag) {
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
