package edu.aitu.algos.sorts;

import edu.aitu.algos.metrics.Metrics;
import java.util.Random;

public class QuickSort {
    private static final Random rnd = new Random();

    public static void sort(int[] a, Metrics m) {
        shuffle(a);
        sort(a, 0, a.length - 1, m);
    }

    private static void shuffle(int[] a){
        Random r = rnd;
        for (int i = a.length - 1; i > 0; i--) {
            int j = r.nextInt(i+1);
            int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
        }
    }

    private static void sort(int[] a, int lo, int hi, Metrics m) {
        while (lo < hi) {
            m.enter();
            int p = partition(a, lo, hi, m);
            int leftSize = p - lo;
            int rightSize = hi - p;
            if (leftSize < rightSize) {
                if (leftSize > 0) sort(a, lo, p-1, m);
                lo = p+1;
            } else {
                if (rightSize > 0) sort(a, p+1, hi, m);
                hi = p-1;
            }
            m.exit();
        }
    }

    private static int partition(int[] a, int lo, int hi, Metrics m) {
        int pivot = a[lo];
        int i = lo+1, j = hi;
        while (true) {
            while (i <= hi) { m.incComparisons(); if (a[i] >= pivot) break; i++; }
            while (j > lo) { m.incComparisons(); if (a[j] <= pivot) break; j--; }
            if (i >= j) break;
            int tmp = a[i]; a[i] = a[j]; a[j] = tmp; m.incSwaps();
        }
        int tmp = a[lo]; a[lo] = a[j]; a[j] = tmp; m.incSwaps();
        return j;
    }
}
