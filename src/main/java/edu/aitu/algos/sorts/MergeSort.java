package edu.aitu.algos.sorts;

import edu.aitu.algos.metrics.Metrics;

public class MergeSort {
    private static final int CUTOFF = 32;

    public static void sort(int[] a, Metrics m) {
        int[] aux = new int[a.length];
        sort(a, aux, 0, a.length - 1, m);
    }

    private static void sort(int[] a, int[] aux, int lo, int hi, Metrics m) {
        if (lo >= hi) return;
        if (hi - lo + 1 <= CUTOFF) {
            insertionSort(a, lo, hi, m);
            return;
        }
        m.enter();
        int mid = lo + (hi - lo)/2;
        sort(a, aux, lo, mid, m);
        sort(a, aux, mid+1, hi, m);
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);
        int i = lo, j = mid+1, k = lo;
        while (i <= mid || j <= hi) {
            if (i > mid) a[k++] = aux[j++];
            else if (j > hi) a[k++] = aux[i++];
            else {
                m.incComparisons();
                if (aux[i] <= aux[j]) a[k++] = aux[i++];
                else a[k++] = aux[j++];
            }
        }
        m.exit();
    }

    private static void insertionSort(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo+1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo) {
                m.incComparisons();
                if (a[j] > key) { a[j+1] = a[j]; j--; }
                else break;
            }
            a[j+1] = key;
        }
    }

    public static boolean isSorted(int[] a) {
        for (int i=1;i<a.length;i++) if (a[i-1] > a[i]) return false;
        return true;
    }
}
