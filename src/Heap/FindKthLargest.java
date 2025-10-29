package Heap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FindKthLargest {
    public int findKthLargest(int[] nums, int k){
        List<Integer> numList = new ArrayList<>();
        for (int num : nums) {
            numList.add(num);
        }
        return quickSelect(numList, k);
    }

    private int quickSelect(List<Integer> numList, int k) {
        List<Integer> big = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();
        List<Integer> small = new ArrayList<>();

        Random rand = new Random();
        int pivot = numList.get(rand.nextInt(numList.size()));

        for (Integer num : numList) {
            if (num > pivot){
                big.add(num);
            } else if (num == pivot) {
                equal.add(num);
            }else {
                small.add(num);
            }
        }

        if (k <= big.size()){
            return quickSelect(big, k);
        }

        if (numList.size() - small.size() < k){
            return quickSelect(small, k - numList.size() + small.size());
        }
        return pivot;
    }
}
