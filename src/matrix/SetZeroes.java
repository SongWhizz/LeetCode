package matrix;

public class SetZeroes {

    public void setZeroes(int[][] matrix){
//        int m = matrix.length;
//        int n = matrix[0].length;
//
//        boolean[] row = new boolean[m];
//        boolean[] col = new boolean[n];
//
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j < n; j++) {
//                if (matrix[i][j] == 0){
//                    row[i] = col[j] = true;
//                }
//            }
//        }
//
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j < n; j++) {
//                if (row[i]|| col[j]){
//                    matrix[i][j] = 0;
//                }
//            }
//        }

        int m = matrix.length;
        int n = matrix[0].length;
        boolean rowFlag = false;
        boolean colFlag = false;

        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0){
                rowFlag = true;
            }
        }

        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0){
                colFlag = true;
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0){
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j] = 0;
                }
            }
        }

        if (rowFlag){
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }

        if (colFlag){
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }
    }
}
