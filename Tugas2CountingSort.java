import java.util.Arrays;
public class Tugas2CountingSort {
    public static void main(String[] args) {
        // 1. Data minimal 8 elemen
        int[] data = {5, 12, 8, 3, 12, 1, 9, 20}; 

        System.out.println("Data Awal: " + Arrays.toString(data));

        countingSortDescending(data);

        System.out.println("Setelah Counting Sort (Descending): " + Arrays.toString(data));
    }

    public static void countingSortDescending(int[] arr) {
        int n = arr.length;

        int max = Arrays.stream(arr).max().getAsInt(); 

        int[] count = new int[max + 1];
        
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }
        System.out.println(Arrays.toString(count));
        int index = 0;
        for (int i = max; i >= 0; i--) {
            while (count[i] > 0) {
                arr[index] = i;
                index++;
                count[i]--;
            }
        }
    }
}
