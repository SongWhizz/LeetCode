package sort;

public class QuickSort {

    /**
     * 快速排序主函数
     *
     * @param arr 要排序的数组
     */
    public void quickSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        quickSortHelper(arr, 0, arr.length - 1);
    }

    /**
     * 递归辅助函数
     *
     * @param arr   要排序的数组
     * @param left  子数组的起始索引
     * @param right 子数组的结束索引
     */
    private void quickSortHelper(int[] arr, int left, int right) {
        // 递归终止条件：当子数组只有一个或没有元素时
        if (left >= right) {
            return;
        }

        // 进行分区，并得到基准元素的最终位置
        int pivotIndex = partition(arr, left, right);

        // 对基准左边的子数组进行递归排序
        quickSortHelper(arr, left, pivotIndex - 1);

        // 对基准右边的子数组进行递归排序
        quickSortHelper(arr, pivotIndex + 1, right);
    }

    /**
     * 分区函数（使用双指针法）
     *
     * @param arr   要分区的数组
     * @param left  分区的起始索引
     * @param right 分区的结束索引
     * @return      基准元素的最终位置
     */
    private int partition(int[] arr, int left, int right) {
        // 选择最右边的元素作为基准
        int pivot = arr[right];
        // i 指向下一个小于基准元素的空闲位置
        int i = left - 1;

        // 遍历从 left 到 right-1 的所有元素
        for (int j = left; j < right; j++) {
            // 如果当前元素小于等于基准
            if (arr[j] <= pivot) {
                i++;
                // 交换 arr[i] 和 arr[j]，将小于基准的元素放到前面
                swap(arr, i, j);
            }
        }
        // 将基准元素放到正确的位置（i+1）
        swap(arr, i + 1, right);

        // 返回基准的最终位置
        return i + 1;
    }

    /**
     * 交换数组中两个元素的位置
     *
     * @param arr 数组
     * @param i   索引 i
     * @param j   索引 j
     */
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 主方法，用于测试
    public static void main(String[] args) {
        int[] data = {4, 7, 8, 9, 1, 5};
        System.out.println("原始数组: ");
        printArray(data);

        QuickSort qs = new QuickSort();
        qs.quickSort(data);

        System.out.println("\n排序后的数组: ");
        printArray(data);
    }

    // 辅助打印数组的方法
    private static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
