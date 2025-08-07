package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.geom.Coordinate;

public class Octant {
    public static int Illllllllllll(double f, double f1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
        double f = coordinate1.x - coordinate0.x;
        double f1 = coordinate1.y - coordinate0.y;
        if(f == 0.0) {
            if(f1 != 0.0) {
                return Octant.Illllllllllll(0.0, f1);
            }
            throw new IllegalArgumentException("Cannot compute the octant for two identical points " + coordinate0);
        }
        return Octant.Illllllllllll(f, f1);
    }
}

