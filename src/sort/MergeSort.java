package sort;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 3, 6, 1, 7, 9, 4};
        mergeSort(arr, 0, arr.length-1);
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left >= right){
            return;
        }
        int mid = (left + right)/2;
        mergeSort(arr, 0, mid);
        mergeSort(arr, mid+1, right);
        mergeArr(arr, left, mid, right);
    }

    private static void mergeArr(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right-left+1];
        int i = left, j = mid + 1, k = 0; // left=0, mid=0, right=1, i=0, j=1
        while (i <= mid && j <= right){
            if (arr[i] <= arr[j]){
                temp[k++] = arr[i++];
            }else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid){
            temp[k++] = arr[i++];
        }

        while (j <= right){
            temp[k++] = arr[j++];
        }

        for (int p = 0; p < temp.length; p++) {
            arr[left+p] = temp[p];
        }
    }
}
