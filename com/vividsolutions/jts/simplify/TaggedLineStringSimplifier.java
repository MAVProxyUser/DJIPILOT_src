package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.LineSegment;

public class TaggedLineStringSimplifier {
    private static LineIntersector iEx;
    private double iKN;
    private LineSegmentIndex iKV;
    private LineSegmentIndex iKW;
    private TaggedLineString iKX;
    private Coordinate[] iKY;
    private int[] iKZ;

    static {
    }

    public TaggedLineStringSimplifier(LineSegmentIndex lineSegmentIndex0, LineSegmentIndex lineSegmentIndex1) {
        this.iKV = new LineSegmentIndex();
        this.iKW = new LineSegmentIndex();
        this.iKN = 0.0;
        this.iKZ = new int[2];
        this.iKV = lineSegmentIndex0;
        this.iKW = lineSegmentIndex1;
    }

    private void Illlllllllllllllllllllllllll(int v, int v1, int v2) {
    }

    public void O00(double f) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0, LineSegment lineSegment1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TaggedLineString taggedLineString0, int[] arr_v, LineSegment lineSegment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TaggedLineString taggedLineString0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, int v, int v1, double[] arr_f) {
        LineSegment lineSegment0 = new LineSegment();
        lineSegment0.p0 = arr_coordinate[v];
        lineSegment0.p1 = arr_coordinate[v1];
        int v2 = v + 1;
        double f = -1.0;
        while(v2 < v1) {
            double f1 = lineSegment0.distance(arr_coordinate[v2]);
            if((f1 > f)) {
                v = v2;
                f = f1;
            }
            ++v2;
        }
        arr_f[0] = f;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TaggedLineString taggedLineString0, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TaggedLineString taggedLineString0, int[] arr_v, LineSegment lineSegment0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TaggedLineString taggedLineString0, int[] arr_v, TaggedLineSegment taggedLineSegment0) {
    }

    private LineSegment bD(int v, int v1) {
    }
}

