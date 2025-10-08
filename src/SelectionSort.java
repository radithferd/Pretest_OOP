
public class SelectionSort {
    public int[] selectionSort(int[] arr, int iterasi) {
        // Jika array kosong atau null
        if (arr == null || arr.length == 0) {
            return arr;
        }

        // Jika iterasi negatif, jangan ubah array
        if (iterasi <= 0) {
            return arr;
        }

        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n - 1 && count < iterasi; i++) {
            int minIndex = i;

            // Cari indeks elemen terkecil dari i ke n
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Tukar elemen terkecil dengan posisi i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;

            count++;
        }

        return arr;
    }
}
