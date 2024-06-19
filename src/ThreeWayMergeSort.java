public class ThreeWayMergeSort {

    // PUBLIC entry point 
    public static void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    // PRIVATE recursive method
    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {

            int length = right - left + 1;
            int third = length / 3;

            int mid1 = left + third - 1;
            int mid2 = left + 2 * third - 1;

            if (mid1 < left) mid1 = left;
            if (mid2 < mid1 + 1) mid2 = mid1 + 1;
            if (mid2 > right) mid2 = right;

            mergeSort(arr, left, mid1);
            mergeSort(arr, mid1 + 1, mid2);
            mergeSort(arr, mid2 + 1, right);

            merge(arr, left, mid1, mid2, right);
        }
    }

    private static void merge(int[] arr, int left, int mid1, int mid2, int right) {

        int[] temp = new int[right - left + 1];
        int i = left, j = mid1 + 1, k = mid2 + 1, t = 0;

        while (i <= mid1 && j <= mid2 && k <= right) {
            if (arr[i] <= arr[j] && arr[i] <= arr[k]) temp[t++] = arr[i++];
            else if (arr[j] <= arr[i] && arr[j] <= arr[k]) temp[t++] = arr[j++];
            else temp[t++] = arr[k++];
        }

        while (i <= mid1 && j <= mid2)
            temp[t++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];

        while (j <= mid2 && k <= right)
            temp[t++] = (arr[j] <= arr[k]) ? arr[j++] : arr[k++];

        while (i <= mid1 && k <= right)
            temp[t++] = (arr[i] <= arr[k]) ? arr[i++] : arr[k++];

        while (i <= mid1) temp[t++] = arr[i++];
        while (j <= mid2) temp[t++] = arr[j++];
        while (k <= right) temp[t++] = arr[k++];

        for (int x = 0; x < temp.length; x++)
            arr[left + x] = temp[x];
    }
}
