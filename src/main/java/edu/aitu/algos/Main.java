package edu.aitu.algos;

import edu.aitu.algos.metrics.Metrics;
import edu.aitu.algos.sorts.MergeSort;
import edu.aitu.algos.sorts.QuickSort;
import edu.aitu.algos.sorts.DeterministicSelect;
import edu.aitu.algos.geometry.ClosestPair;
import edu.aitu.algos.geometry.ClosestPair.Point;

import java.io.IOException;
import java.util.Random;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        String algo = "mergesort";
        int n = 10000;
        int trials = 3;
        String out = "metrics.csv";
        for (int i=0;i<args.length;i++){
            switch(args[i]){
                case "--algo": algo = args[++i]; break;
                case "--n": n = Integer.parseInt(args[++i]); break;
                case "--trials": trials = Integer.parseInt(args[++i]); break;
                case "--out": out = args[++i]; break;
            }
        }
        java.nio.file.Files.write(java.nio.file.Paths.get(out), "algorithm,n,trial,time_ms,max_depth,comparisons,allocations\n".getBytes());

        Random r = new Random(123);
        for (int t=1;t<=trials;t++){
            Metrics m = new Metrics();
            if (algo.equalsIgnoreCase("mergesort")) {
                int[] a = randomArray(n, r);
                m.startTimer(); MergeSort.sort(a, m); m.stopTimer();
                String line = m.csvLine("mergesort", n, t);
                m.appendCsv(out, line);
            } else if (algo.equalsIgnoreCase("quicksort")) {
                int[] a = randomArray(n, r);
                m.startTimer(); QuickSort.sort(a, m); m.stopTimer();
                String line = m.csvLine("quicksort", n, t);
                m.appendCsv(out, line);
            } else if (algo.equalsIgnoreCase("select")) {
                int[] a = randomArray(n, r);
                int k = n/2;
                m.startTimer(); int val = DeterministicSelect.select(Arrays.copyOf(a, a.length), k, m); m.stopTimer();
                String line = m.csvLine("select", n, t);
                m.appendCsv(out, line);
            } else if (algo.equalsIgnoreCase("closest")) {
                Point[] pts = new Point[n];
                for (int i=0;i<n;i++) pts[i] = new Point(r.nextDouble(), r.nextDouble());
                m.startTimer(); double d = ClosestPair.closest(pts, m); m.stopTimer();
                String line = m.csvLine("closest", n, t);
                m.appendCsv(out, line);
            }
            System.out.println("Finished trial " + t);
        }
    }

    private static int[] randomArray(int n, Random r){
        int[] a = new int[n];
        for (int i=0;i<n;i++) a[i] = r.nextInt();
        return a;
    }
}
