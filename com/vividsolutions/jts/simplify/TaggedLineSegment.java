package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineSegment;

public class TaggedLineSegment extends LineSegment {
    private int index;
    private Geometry parent;

    public TaggedLineSegment(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public TaggedLineSegment(Coordinate coordinate0, Coordinate coordinate1, Geometry geometry0, int v) {
    }

    public int getIndex() {
    }

    public Geometry getParent() {
    }
}

