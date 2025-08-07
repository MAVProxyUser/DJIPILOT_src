package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;

public class InteriorIntersectionFinder implements SegmentIntersector {
    private LineIntersector iEx;
    private boolean iGo;
    private Coordinate iGp;
    private Coordinate[] iGq;

    public InteriorIntersectionFinder(LineIntersector lineIntersector0) {
        this.iGo = false;
        this.iGp = null;
        this.iGq = null;
        this.iEx = lineIntersector0;
        this.iGp = null;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0, int v) {
    }

    @Override  // com.vividsolutions.jts.noding.SegmentIntersector
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0, int v, SegmentString segmentString1, int v1) {
    }

    public boolean cFH() {
    }

    public Coordinate cIT() {
    }

    public Coordinate[] cIU() {
    }

    @Override  // com.vividsolutions.jts.noding.SegmentIntersector
    public boolean isDone() {
    }

    public void oY(boolean z) {
    }
}

