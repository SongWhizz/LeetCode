package greedy;

import java.util.Arrays;
import java.util.Comparator;

public class MinimumBoxes {

    public int minimumBoxes(int[] apple, int[] capacity){
        int sum = 0;
        for (int num : apple) {
            sum += num;
        }

        Arrays.sort(capacity);
        int m = capacity.length;
        int i = m-1;
        while (sum>0){
            sum -= capacity[i--];
        }

        return m - i - 1;
    }
}
