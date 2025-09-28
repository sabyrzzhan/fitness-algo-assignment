package edu.aitu.algos.tests;

import edu.aitu.algos.sorts.MergeSort;
import edu.aitu.algos.metrics.Metrics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;

public class MergeSortTest {
    @Test
    public void testSorting() {
        Random r = new Random(42);
        int[] a = new int[1000];
        for (int i=0;i<a.length;i++) a[i] = r.nextInt();
        Metrics m = new Metrics();
        MergeSort.sort(a, m);
        assertTrue(MergeSort.isSorted(a));
    }
}
