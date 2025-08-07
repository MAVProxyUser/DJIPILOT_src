package com.vividsolutions.jts.geom;

public class TopologyException extends RuntimeException {
    private Coordinate pt;

    public TopologyException(String s) {
    }

    public TopologyException(String s, Coordinate coordinate0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Coordinate coordinate0) {
        return coordinate0 == null ? s : s + " [ " + coordinate0 + " ]";
    }

    public Coordinate getCoordinate() {
    }
}

