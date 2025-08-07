package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import java.util.Collection;
import java.util.List;

public class SegmentString {
    private Object data;
    private Coordinate[] iBu;
    private SegmentNodeList iGD;

    public SegmentString(Coordinate[] arr_coordinate, Object object0) {
    }

    public int Ea(int v) {
    }

    public static List Wwwwwwwwwwwwwwww(Collection collection0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, int v, int v1) {
        for(int v2 = 0; v2 < lineIntersector0.cFI(); ++v2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineIntersector0, v, v1, v2);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, int v, int v1, int v2) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Coordinate(lineIntersector0.Df(v2)), v);
    }

    public SegmentNodeList cJj() {
    }

    public Coordinate getCoordinate(int v) {
    }

    public Coordinate[] getCoordinates() {
    }

    public Object getData() {
    }

    public boolean isClosed() {
    }

    public void setData(Object object0) {
    }

    public int size() {
        return this.iBu.length;
    }
}

