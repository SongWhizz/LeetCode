package sort;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysSort {

    public static void main(String[] args) {
        int[] arr = new int[]{2,5,8,9,6,1};
        System.out.println("排序前："+ Arrays.toString(arr));
        Arrays.sort(arr); // 默认为升序
        System.out.println("排序后："+Arrays.toString(arr));

        int[] arr2 = new int[]{5,4,3,2,1};
        System.out.println("排序前："+Arrays.toString(arr2));
        Arrays.sort(arr,1,4); //数组部分排序
        System.out.println("排序后："+Arrays.toString(arr2));

        Integer[] arr3 = {1,5,8,4,2,6,4};
        System.out.println("排序前："+Arrays.toString(arr));
        Arrays.sort(arr3, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1; // 后减前
            }
        });


        System.out.println("排序后："+Arrays.toString(arr3));
    }
}
