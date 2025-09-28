package edu.aitu.algos.sorts;

import edu.aitu.algos.metrics.Metrics;
import java.util.Arrays;

public class DeterministicSelect {
    public static int select(int[] a, int k, Metrics m) {
        return select(a, 0, a.length - 1, k, m);
    }

    private static int select(int[] a, int lo, int hi, int k, Metrics m) {
        if (lo == hi) return a[lo];
        m.enter();
        int pivot = medianOfMedians(a, lo, hi, m);
        int p = partitionAroundPivot(a, lo, hi, pivot, m);
        int leftSize = p - lo;
        int result;
        if (k == leftSize) result = a[p];
        else if (k < leftSize) result = select(a, lo, p - 1, k, m);
        else result = select(a, p + 1, hi, k - leftSize - 1, m);
        m.exit();
        return result;
    }

    private static int medianOfMedians(int[] a, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        int numGroups = (n + 4) / 5;
        for (int i = 0; i < numGroups; i++) {
            int subLo = lo + i*5;
            int subHi = Math.min(subLo + 4, hi);
            insertionSort(a, subLo, subHi, m);
            int medianIdx = subLo + (subHi - subLo)/2;
            int targetIdx = lo + i;
            int tmp = a[targetIdx]; a[targetIdx] = a[medianIdx]; a[medianIdx] = tmp;
            m.incAlloc();
        }
        return select(a, lo, lo + numGroups - 1, numGroups/2, m);
    }

    private static int partitionAroundPivot(int[] a, int lo, int hi, int pivotVal, Metrics m) {
        int i = lo;
        int j = hi;
        while (i <= j) {
            while (i <= hi) { m.incComparisons(); if (a[i] < pivotVal) i++; else break; }
            while (j >= lo) { m.incComparisons(); if (a[j] > pivotVal) j--; else break; }
            if (i <= j) {
                int tmp = a[i]; a[i++] = a[j]; a[j--] = tmp; m.incSwaps();
            }
        }
        return j+1;
    }

    private static void insertionSort(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo+1; i <= hi; i++) {
            int key = a[i]; int j = i-1;
            while (j >= lo) {
                m.incComparisons();
                if (a[j] > key) { a[j+1] = a[j]; j--; }
                else break;
            }
            a[j+1] = key;
        }
    }
}
