package skill;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SingleNumber {

    public int singleNumber(int[] nums){
        return 0;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 2};
        Map<Integer, Integer> map = new HashMap<>();

//        for (int num : nums) {
//            int temp = map.getOrDefault(num, 0);
//            map.put(num, temp+1);
//        }
//        for (Integer key : map.keySet()) {
//            if (map.get(key) == 2){
//                System.out.println(key);
//                break;
//            }
//        }

        List<Integer> list = new ArrayList<>();
        for (Integer num : nums) {
            if (list.contains(num)){
                list.remove(num);
            }else {
                list.add(num);
            }
        }
        System.out.println(list.size());
        System.out.println(list.get(0));
    }
}
