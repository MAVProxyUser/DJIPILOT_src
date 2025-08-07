package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import java.util.ArrayList;
import java.util.List;

public class TaggedLineString {
    private LineString iKR;
    private TaggedLineSegment[] iKS;
    private List iKT;
    private int iKU;

    public TaggedLineString(LineString lineString0) {
    }

    public TaggedLineString(LineString lineString0, int v) {
        this.iKT = new ArrayList();
        this.iKR = lineString0;
        this.iKU = v;
        this.init();
    }

    public TaggedLineSegment Ev(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0) {
    }

    public int cLf() {
    }

    public LineString cLg() {
        return this.iKR;
    }

    public Coordinate[] cLh() {
    }

    public Coordinate[] cLi() {
    }

    public int cLj() {
        int v = this.iKT.size();
        return v == 0 ? 0 : v + 1;
    }

    public TaggedLineSegment[] cLk() {
    }

    public LineString cLl() {
    }

    public LinearRing cLm() {
    }

    private static Coordinate[] eB(List list0) {
    }

    private void init() {
    }
}

