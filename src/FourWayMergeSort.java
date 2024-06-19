public class FourWayMergeSort {

    // Public entry point
    public static void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    // Recursive divide-and-conquer method
    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {

            int length = right - left + 1;
            int quarter = length / 4;

            int m1 = left + quarter - 1;
            int m2 = left + 2 * quarter - 1;
            int m3 = left + 3 * quarter - 1;

            if (m1 < left) m1 = left;
            if (m2 < m1 + 1) m2 = m1 + 1;
            if (m3 < m2 + 1) m3 = m2 + 1;
            if (m3 > right) m3 = right;

            // Divide
            mergeSort(arr, left, m1);
            mergeSort(arr, m1 + 1, m2);
            mergeSort(arr, m2 + 1, m3);
            mergeSort(arr, m3 + 1, right);

            // Combine
            merge(arr, left, m1, m2, m3, right);
        }
    }

    // Merge four sorted subarrays
    private static void merge(int[] arr,
                              int left, int m1, int m2, int m3, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = m1 + 1;
        int k = m2 + 1;
        int l = m3 + 1;
        int t = 0;

        // Merge while all four subarrays have elements
        while (i <= m1 && j <= m2 && k <= m3 && l <= right) {
            int min = arr[i];
            int src = 1;

            if (arr[j] < min) { min = arr[j]; src = 2; }
            if (arr[k] < min) { min = arr[k]; src = 3; }
            if (arr[l] < min) { min = arr[l]; src = 4; }

            if (src == 1) temp[t++] = arr[i++];
            else if (src == 2) temp[t++] = arr[j++];
            else if (src == 3) temp[t++] = arr[k++];
            else temp[t++] = arr[l++];
        }

        // One of the four is exhausted --> merge remaining three

        while (i <= m1 && j <= m2 && k <= m3) {
            if (arr[i] <= arr[j] && arr[i] <= arr[k]) temp[t++] = arr[i++];
            else if (arr[j] <= arr[i] && arr[j] <= arr[k]) temp[t++] = arr[j++];
            else temp[t++] = arr[k++];
        }

        while (i <= m1 && j <= m2 && l <= right) {
            if (arr[i] <= arr[j] && arr[i] <= arr[l]) temp[t++] = arr[i++];
            else if (arr[j] <= arr[i] && arr[j] <= arr[l]) temp[t++] = arr[j++];
            else temp[t++] = arr[l++];
        }

        while (i <= m1 && k <= m3 && l <= right) {
            if (arr[i] <= arr[k] && arr[i] <= arr[l]) temp[t++] = arr[i++];
            else if (arr[k] <= arr[i] && arr[k] <= arr[l]) temp[t++] = arr[k++];
            else temp[t++] = arr[l++];
        }

        while (j <= m2 && k <= m3 && l <= right) {
            if (arr[j] <= arr[k] && arr[j] <= arr[l]) temp[t++] = arr[j++];
            else if (arr[k] <= arr[j] && arr[k] <= arr[l]) temp[t++] = arr[k++];
            else temp[t++] = arr[l++];
        }

        // Two-way merges
        while (i <= m1 && j <= m2)
            temp[t++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];

        while (i <= m1 && k <= m3)
            temp[t++] = (arr[i] <= arr[k]) ? arr[i++] : arr[k++];

        while (i <= m1 && l <= right)
            temp[t++] = (arr[i] <= arr[l]) ? arr[i++] : arr[l++];

        while (j <= m2 && k <= m3)
            temp[t++] = (arr[j] <= arr[k]) ? arr[j++] : arr[k++];

        while (j <= m2 && l <= right)
            temp[t++] = (arr[j] <= arr[l]) ? arr[j++] : arr[l++];

        while (k <= m3 && l <= right)
            temp[t++] = (arr[k] <= arr[l]) ? arr[k++] : arr[l++];

        // Copy any remaining single subarray
        while (i <= m1) temp[t++] = arr[i++];
        while (j <= m2) temp[t++] = arr[j++];
        while (k <= m3) temp[t++] = arr[k++];
        while (l <= right) temp[t++] = arr[l++];

        // Copy back
        for (int x = 0; x < temp.length; x++)
            arr[left + x] = temp[x];
    }
}
