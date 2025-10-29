package skill;

public class SortColors {

    public void sortColors(int[] nums){
//        int p0 = 0;
//        int p1 = 0;
//
//        for (int i = 0; i < nums.length; i++) {
//            int tmp = nums[i];
//            nums[i] = 2;
//            if (tmp <= 1){
//                nums[p1++] = 1;
//            }
//            if (tmp == 0){
//                nums[p0++] = 0;
//            }
//        }

        int ptr = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0){
                int temp = nums[ptr];
                nums[ptr++] = 0;
                nums[i] = temp;
            }
        }

        for (int i = ptr; i < nums.length; i++) {
            if (nums[i] == 1){
                int temp = nums[ptr];
                nums[ptr++] = 0;
                nums[i] = temp;
            }
        }
    }
}

// 1 2 4 3
// 4 5 2 6 3 1
// 4 5 3 6 2 1
// 4 5 3 1 2 6
