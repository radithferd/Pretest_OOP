
public class SequentialSearch {
    public int[] sequentialSearch(int[] arr, int target) {
        // Jika array kosong atau null
        if (arr == null || arr.length == 0) {
            return new int[] { -1, 0 };
        }

        int index = -1;
        int iterations = 0;

        for (int i = 0; i < arr.length; i++) {
            iterations++;
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        // Return [index ditemukan / -1, jumlah iterasi]
        return new int[] { index, iterations };
    }
}
