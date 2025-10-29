package huisu;

import java.util.*;

public class NQueens {

    public List<List<String>> solveQueens(int n){
        List<List<String>> solutions = new ArrayList<>();
        int[] queues = new int[n];
        Arrays.fill(queues, -1);
        Set<Integer> columns = new HashSet<>();
        Set<Integer> diagonals1 = new HashSet<>();
        Set<Integer> diagonals2 = new HashSet<>();
        findSolutions(solutions, queues, n, 0, columns, diagonals1, diagonals2);
        return solutions;
    }

    private void findSolutions(List<List<String>> solutions, int[] queues, int n, int row, Set<Integer> columns, Set<Integer> diagonals1, Set<Integer> diagonals2) {
        if (row == n){
            List<String> temp = generatedRes(queues, n);
            solutions.add(temp);
        }else {
            for (int i = 0; i < n; i++) {
                if (columns.contains(i)){
                    continue;
                }
                int dia1 = row - i;
                if (diagonals1.contains(dia1)){
                    continue;
                }
                int dia2 = row + i;
                if (diagonals2.contains(dia2)){
                    continue;
                }
                queues[row] = i;
                columns.add(i);
                diagonals1.add(dia1);
                diagonals2.add(dia2);

                findSolutions(solutions, queues, n, row+1, columns, diagonals1, diagonals2);

                queues[row] = -1;
                columns.remove(i);
                diagonals1.remove(dia1);
                diagonals2.remove(dia2);
            }
        }
    }

    private List<String> generatedRes(int[] queues, int n) {
        List<String> tmp = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[queues[i]] = 'Q';
            tmp.add(new String(row));
        }
        return tmp;
    }
}
