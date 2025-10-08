
public class BubbleSort {
    public int[] bubbleSort(int[] arr, int iterasi) {
        // Jika array null atau panjangnya 0
        if (arr == null || arr.length == 0) {
            return arr;
        }

        // Jika iterasi negatif, kembalikan array tanpa diubah
        if (iterasi <= 0) {
            return arr;
        }

        int n = arr.length;
        int count = 0;
        boolean swapped;

        // Lakukan bubble sort sebanyak 'iterasi' atau sampai selesai
        for (int i = 0; i < n - 1 && count < iterasi; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tukar elemen
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            count++;
            if (!swapped) break; // Sudah terurut
        }
        return arr;
    }
}

