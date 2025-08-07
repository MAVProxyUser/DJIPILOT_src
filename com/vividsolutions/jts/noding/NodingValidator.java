package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import java.util.Collection;
import java.util.Iterator;

public class NodingValidator {
    private LineIntersector iEx;
    private Collection iGm;

    public NodingValidator(Collection collection0) {
    }

    private void Wwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0, int v, SegmentString segmentString1, int v1) {
        if(segmentString0 == segmentString1 && v == v1) {
            return;
        }
        Coordinate coordinate0 = segmentString0.getCoordinates()[v];
        Coordinate coordinate1 = segmentString0.getCoordinates()[v + 1];
        Coordinate coordinate2 = segmentString1.getCoordinates()[v1];
        Coordinate coordinate3 = segmentString1.getCoordinates()[v1 + 1];
        this.iEx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, coordinate1, coordinate2, coordinate3);
        if((this.iEx.cFH()) && ((this.iEx.cFL()) || (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iEx, coordinate0, coordinate1)) || (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iEx, coordinate2, coordinate3)))) {
            throw new RuntimeException("found non-noded intersection at " + coordinate0 + "-" + coordinate1 + " and " + coordinate2 + "-" + coordinate3);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0) {
        Coordinate[] arr_coordinate = segmentString0.getCoordinates();
        for(int v = 0; v < arr_coordinate.length - 2; ++v) {
            this.Wwwwwwwwwwwww(arr_coordinate[v], arr_coordinate[v + 1], arr_coordinate[v + 2]);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Collection collection0) {
        Iterator iterator0 = collection0.iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Coordinate[] arr_coordinate = ((SegmentString)object0).getCoordinates();
            int v = 1;
            while(true) {
                if(v >= arr_coordinate.length - 1) {
                    continue label_1;
                }
                if(arr_coordinate[v].equals(coordinate0)) {
                    throw new RuntimeException("found endpt/interior pt intersection at index " + v + " :pt " + coordinate0);
                }
                ++v;
            }
            throw new RuntimeException("found endpt/interior pt intersection at index " + v + " :pt " + coordinate0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0, SegmentString segmentString1) {
        Coordinate[] arr_coordinate = segmentString0.getCoordinates();
        Coordinate[] arr_coordinate1 = segmentString1.getCoordinates();
        for(int v = 0; v < arr_coordinate.length - 1; ++v) {
            for(int v1 = 0; v1 < arr_coordinate1.length - 1; ++v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(segmentString0, v, segmentString1, v1);
            }
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, Coordinate coordinate0, Coordinate coordinate1) {
    }

    public void cGV() {
        this.cJe();
        this.cIS();
        this.cJd();
    }

    private void cIS() {
    }

    private void cJd() {
    }

    private void cJe() {
    }
}

