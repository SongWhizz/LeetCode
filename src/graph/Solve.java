package graph;

public class Solve {
    private static int DIRS[][] = {{-1,0}, {1,0}, {0,-1}, {0,1}};
    public void solve(char[][] board){
        int m = board.length;
        int n = board[0].length;
        if (m == 0){
            return;
        }

        for (int i = 0; i < m; i++) {
            dfs(board, i, 0);
            dfs(board, i, n-1);
        }

        for (int j = 1; j < n - 1; j++) {
            dfs(board, 0, j);
            dfs(board, n-1, j);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'A'){
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(char[][] board, int i, int j) {
        if (i<0 || i>=board.length || j<0 || j>=board[0].length || board[i][j]!='O'){
            return;
        }

        board[i][j] = 'A';
        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            dfs(board, x, y);
        }
    }
}
