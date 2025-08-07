package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.geom.Coordinate;

public class Quadrant {
    public static boolean DG(int v) {
    }

    public static int Illlllllllllllllllll(double f, double f1) {
        int v = Double.compare(f, 0.0);
        if(v == 0 && f1 == 0.0) {
            throw new IllegalArgumentException("Cannot compute the quadrant for point ( " + f + ", " + 0.0 + " )");
        }
        if(v >= 0) {
            return f1 >= 0.0 ? 0 : 3;
        }
        return f1 >= 0.0 ? 1 : 2;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public static boolean bv(int v, int v1) {
    }

    public static int bw(int v, int v1) {
        if(v == v1) {
            return v;
        }
        if((v - v1 + 4) % 4 == 2) {
            return -1;
        }
        int v2 = v >= v1 ? v1 : v;
        if(v <= v1) {
            v = v1;
        }
        return v2 != 0 || v != 3 ? v2 : 3;
    }

    public static boolean bx(int v, int v1) {
    }
}

