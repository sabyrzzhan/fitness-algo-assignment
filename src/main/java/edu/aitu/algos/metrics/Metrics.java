package edu.aitu.algos.metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class Metrics {
    private long start;
    private long stop;
    private int maxDepth = 0;
    private ThreadLocal<Integer> depth = ThreadLocal.withInitial(() -> 0);
    private AtomicInteger comparisons = new AtomicInteger(0);
    private AtomicInteger swaps = new AtomicInteger(0);
    private AtomicInteger allocations = new AtomicInteger(0);

    public void startTimer(){ start = System.nanoTime(); }
    public void stopTimer(){ stop = System.nanoTime(); }
    public long elapsedMillis(){ return (stop - start) / 1_000_000L; }

    public void enter() {
        int d = depth.get() + 1;
        depth.set(d);
        if (d > maxDepth) maxDepth = d;
    }
    public void exit(){ depth.set(depth.get() - 1); }

    public void incComparisons(){ comparisons.incrementAndGet(); }
    public void incSwaps(){ swaps.incrementAndGet(); }
    public void incAlloc(){ allocations.incrementAndGet(); }

    public int getMaxDepth(){ return maxDepth; }
    public int getComparisons(){ return comparisons.get(); }
    public int getAllocations(){ return allocations.get(); }

    public String csvLine(String algorithm, int n, int trial) {
        return String.format("%s,%d,%d,%d,%d,%d,%d\n",
            algorithm, n, trial, elapsedMillis(), maxDepth, comparisons.get(), allocations.get());
    }

    public void appendCsv(String outFile, String line) throws IOException {
        try(FileWriter fw = new FileWriter(outFile, true)) {
            fw.write(line);
        }
    }
}
