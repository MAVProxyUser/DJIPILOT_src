package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;

public class CGAlgorithms {
    public static final int LEFT;
    public static final int RIGHT;
    public static final int iBl;
    public static final int iBm;
    public static final int iBs;
    public static final int iBt;

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        if(coordinate1.equals(coordinate2)) {
            return coordinate0.distance(coordinate1);
        }
        double f = ((coordinate0.x - coordinate1.x) * (coordinate2.x - coordinate1.x) + (coordinate0.y - coordinate1.y) * (coordinate2.y - coordinate1.y)) / ((coordinate2.x - coordinate1.x) * (coordinate2.x - coordinate1.x) + (coordinate2.y - coordinate1.y) * (coordinate2.y - coordinate1.y));
        if((f <= 0.0)) {
            return coordinate0.distance(coordinate1);
        }
        return f >= 1.0 ? coordinate0.distance(coordinate2) : Math.abs(((coordinate1.y - coordinate0.y) * (coordinate2.x - coordinate1.x) - (coordinate1.x - coordinate0.x) * (coordinate2.y - coordinate1.y)) / ((coordinate2.x - coordinate1.x) * (coordinate2.x - coordinate1.x) + (coordinate2.y - coordinate1.y) * (coordinate2.y - coordinate1.y))) * Math.sqrt((coordinate2.x - coordinate1.x) * (coordinate2.x - coordinate1.x) + (coordinate2.y - coordinate1.y) * (coordinate2.y - coordinate1.y));
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate[] arr_coordinate) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate[] arr_coordinate) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }
}

