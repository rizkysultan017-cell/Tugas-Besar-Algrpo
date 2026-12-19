public class QuickSort {
    private static long comparisons;

    public static long sort(int[] arr) {
        comparisons = 0;
        if (arr != null && arr.length > 1) {
            quickSortRec(arr, 0, arr.length - 1);
        }
        return comparisons;
    }

    // Tail-call elimination agar kedalaman stack tetap O(log n) pada data terurut/terbalik
    private static void quickSortRec(int[] arr, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(arr, low, high);
            if (pivotIndex - low < high - pivotIndex) {
                quickSortRec(arr, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                quickSortRec(arr, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // Pivot elemen terakhir sesuai Modul 3
        int i = low - 1;

        for (int j = low; j < high; j++) {
            comparisons++;
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        if (i != j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}