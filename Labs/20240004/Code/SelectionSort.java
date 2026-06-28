package algorithms;

public class SelectionSort implements SortStrategy {
    public void sort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j] < arr[min]) min = j;

            int t = arr[i];
            arr[i] = arr[min];
            arr[min] = t;
        }
    }
}