package com.vividsolutions.jts.geom;

import com.vividsolutions.jts.algorithm.Angle;
import com.vividsolutions.jts.algorithm.HCoordinate;

public class Triangle {
    public Coordinate iCE;
    public Coordinate p0;
    public Coordinate p1;

    public Triangle(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        this.p0 = coordinate0;
        this.p1 = coordinate1;
        this.iCE = coordinate2;
    }

    public static double Wwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static Coordinate Wwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static double Wwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        double f = coordinate0.distance(coordinate1);
        double f1 = coordinate1.distance(coordinate2);
        double f2 = coordinate2.distance(coordinate0);
        if((f1 > f)) {
            f = f1;
        }
        return f2 > f ? f2 : f;
    }

    public static Coordinate Wwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static Coordinate Wwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        double f = coordinate1.distance(coordinate2);
        double f1 = coordinate0.distance(coordinate2);
        double f2 = coordinate0.distance(coordinate1);
        double f3 = f + f1 + f2;
        return new Coordinate((coordinate0.x * f + coordinate1.x * f1 + coordinate2.x * f2) / f3, (f * coordinate0.y + f1 * coordinate1.y + f2 * coordinate2.y) / f3);
    }

    public static Coordinate Wwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static HCoordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        if(!Angle.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, coordinate1, coordinate2)) {
            return false;
        }
        return !Angle.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate1, coordinate2, coordinate0) ? false : Angle.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate2, coordinate0, coordinate1);
    }

    public Coordinate cGd() {
    }
}

