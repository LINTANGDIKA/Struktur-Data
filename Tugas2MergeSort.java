import java.util.Arrays;
public class Tugas2MergeSort {
    public static void main(String[] args) {
       
        int[] data = {15, 70, 3, 45, 12, 90, 22, 5}; 
        
        System.out.println("Data Awal: " + Arrays.toString(data));
        
        
        mergeSort(data, 0, data.length - 1);
        
        System.out.println("Setelah Merge Sort (Descending): " + Arrays.toString(data));
    }

    
    public static void mergeSort(int[] arr, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = (kiri + kanan) / 2;

            
            mergeSort(arr, kiri, tengah);
            mergeSort(arr, tengah + 1, kanan);

            merge(arr, kiri, tengah, kanan);
        }
    }

   
    public static void merge(int[] arr, int kiri, int tengah, int kanan) {
  
        int n1 = tengah - kiri + 1;
        int n2 = kanan - tengah;

        
        int[] ArrayKiri = new int[n1];
        int[] ArrayKanan = new int[n2];

        
        for (int i = 0; i < n1; ++i)
            ArrayKiri[i] = arr[kiri + i];
        for (int j = 0; j < n2; ++j)
            ArrayKanan[j] = arr[tengah + 1 + j];

       
        int i = 0, j = 0;
        int k = kiri;
        
        while (i < n1 && j < n2) {
            
            if (ArrayKiri[i] >= ArrayKanan[j]) { 
                arr[k] = ArrayKiri[i];
                i++;
            } else {
                arr[k] = ArrayKanan[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = ArrayKiri[i];
            i++; k++;
        }
        while (j < n2) {
            arr[k] = ArrayKanan[j];
            j++; k++;
        }
    }
}
