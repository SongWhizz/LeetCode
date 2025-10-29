package sort;

// https://blog.csdn.net/justidle/article/details/104203958?ops_request_misc=%257B%2522request%255Fid%2522%253A%2522c1a4205cc8f90504539e8e5cc032410c%2522%252C%2522scm%2522%253A%252220140713.130102334..%2522%257D&request_id=c1a4205cc8f90504539e8e5cc032410c&biz_id=0&utm_medium=distribute.pc_search_result.none-task-blog-2~all~top_positive~default-1-104203958-null-null.142^v102^pc_search_result_base6&utm_term=%E5%BD%92%E5%B9%B6%E6%8E%92%E5%BA%8F&spm=1018.2226.3001.4187
public class MergeSort2 {
    public static void main(String[] args) {
        int[] nums = new int[]{9, 8, 7, 6, 5, 4, 3, 2, 10};
        int[] newNums = mergeSort(nums, 0, nums.length-1);
        for (int x : newNums) {
            System.out.println(x);
        }
    }

    private static int[] mergeSort(int[] nums, int l, int h) {
        if (l == h){
            return new int[]{nums[l]};
        }

        int mid  = l + (h-l) / 2;
        int[] leftArr = mergeSort(nums, l, mid);
        int[] rightArr = mergeSort(nums, mid+1, h);
        int[] newNum = new int[leftArr.length+rightArr.length];

        int m=0, i=0, j=0;
        while (i<leftArr.length && j<rightArr.length){
            newNum[m++] = leftArr[i] < rightArr[j] ? leftArr[i++] : rightArr[j++];
        }

        while (i < leftArr.length){
            newNum[m++] = leftArr[i++];
        }

        while (j < rightArr.length){
            newNum[m++] = rightArr[j++];
        }
        return newNum;
    }
}
