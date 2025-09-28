package edu.aitu.algos.geometry;

import edu.aitu.algos.metrics.Metrics;
import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {
    public static class Point { public final double x, y; public Point(double x, double y){this.x=x;this.y=y;} }

    public static double closest(Point[] pts, Metrics m) {
        Point[] copy = Arrays.copyOf(pts, pts.length);
        Arrays.sort(copy, Comparator.comparingDouble(p -> p.x));
        return closestRec(copy, 0, copy.length, m);
    }

    private static double closestRec(Point[] pts, int lo, int hi, Metrics m) {
        int n = hi - lo;
        if (n <= 3) return bruteForce(pts, lo, hi, m);
        m.enter();
        int mid = lo + n/2;
        double midx = pts[mid].x;
        double d1 = closestRec(pts, lo, mid, m);
        double d2 = closestRec(pts, mid, hi, m);
        double d = Math.min(d1, d2);

        Point[] strip = new Point[n];
        int sz = 0;
        for (int i = lo; i < hi; i++) {
            if (Math.abs(pts[i].x - midx) < d) strip[sz++] = pts[i];
        }
        Arrays.sort(strip, 0, sz, Comparator.comparingDouble(p -> p.y));
        for (int i = 0; i < sz; i++) {
            for (int j = i+1; j < sz && (strip[j].y - strip[i].y) < d; j++) {
                double dist = distance(strip[i], strip[j]);
                if (dist < d) d = dist;
            }
        }
        m.exit();
        return d;
    }

    private static double bruteForce(Point[] pts, int lo, int hi, Metrics m) {
        double best = Double.POSITIVE_INFINITY;
        for (int i = lo; i < hi; i++) for (int j = i+1; j < hi; j++) {
            double d = distance(pts[i], pts[j]);
            if (d < best) best = d;
        }
        return best;
    }

    private static double distance(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y; return Math.hypot(dx, dy);
    }
}
