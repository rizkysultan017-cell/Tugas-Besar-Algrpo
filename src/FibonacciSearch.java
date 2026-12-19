public class FibonacciSearch {
    public static SearchResult search(int[] arr, int target) {
        int n = arr.length;
        if (n == 0) {
            return new SearchResult(-1, 0);
        }

        int fibMMm2 = 0;
        int fibMMm1 = 1;
        int fibM = fibMMm2 + fibMMm1;

        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm2 + fibMMm1;
        }

        int offset = -1;
        long comparisons = 0;

        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);

            comparisons++;
            if (arr[i] < target) {
                if (i == n - 1) {
                    return new SearchResult(-1, comparisons);
                }
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;
            } else if (arr[i] > target) {
                fibM = fibMMm2;
                fibMMm1 = fibMMm1 - fibMMm2;
                fibMMm2 = fibM - fibMMm1;
            } else {
                return new SearchResult(i, comparisons);
            }
        }

        if (fibMMm1 == 1 && offset + 1 < n) {
            comparisons++;
            if (arr[offset + 1] == target) {
                return new SearchResult(offset + 1, comparisons);
            }
        }

        return new SearchResult(-1, comparisons);
    }
}