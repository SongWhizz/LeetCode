package greedy;

import java.util.Arrays;

public class MaximumBags {

    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks){
        int n = capacity.length;
        int[] freeCapacity = new int[n];
        int freeSum = 0;
        for (int i = 0; i < n; i++) {
            freeCapacity[i] = capacity[i] - rocks[i];
            freeSum += capacity[i] - rocks[i];
        }
        Arrays.sort(freeCapacity);
        for (int i = 0; additionalRocks>0; i++) {
            if (freeCapacity[i] > additionalRocks){
                break;
            }else {
                additionalRocks -= freeCapacity[i];
                freeCapacity[i] = 0;
            }
        }

        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (freeCapacity[i] == 0){
                cnt++;
            }
        }
        return cnt;
    }
}
