public class MergeSort implements SortStrategy {
    @Override
    public void sort(int[] arr) {
        if (arr.length <= 1) return;
        
        int mid = arr.length / 2;
        int[] l = new int[mid];
        int[] r = new int[arr.length - mid];

        for (int i = 0; i < mid; i++) l[i] = arr[i];
        for (int i = mid; i < arr.length; i++) r[i-mid] = arr[i];

        sort(l);
        sort(r);

        merge(arr, l, r);
    }

    private void merge(int[] arr, int[] l, int[] r) {
        int i=0, j=0, k=0;
        while (i<l.length && j<r.length) arr[k++] = (l[i]<=r[j]) ? l[i++] : r[j++];
        while (i<l.length) arr[k++] = l[i++];
        while (j<r.length) arr[k++] = r[j++];
    }
}