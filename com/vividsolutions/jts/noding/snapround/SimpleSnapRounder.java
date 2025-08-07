package com.vividsolutions.jts.noding.snapround;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.noding.Noder;
import com.vividsolutions.jts.noding.SegmentString;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class SimpleSnapRounder implements Noder {
    private LineIntersector iEx;
    private final double iGL;
    private final PrecisionModel iGw;
    private Collection iGx;

    public SimpleSnapRounder(PrecisionModel precisionModel0) {
    }

    public void Wwwwwwwwwwww(Collection collection0) {
        Iterator iterator0 = collection0.iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            SegmentString segmentString0 = (SegmentString)object0;
            Iterator iterator1 = collection0.iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_1;
                }
                Object object1 = iterator1.next();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(segmentString0, ((SegmentString)object1));
            }
        }
    }

    private void Wwwwwwwwwwwwww(Collection collection0) {
    }

    @Override  // com.vividsolutions.jts.noding.Noder
    public void Wwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0, SegmentString segmentString1) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, LineIntersector lineIntersector0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotPixel hotPixel0, SegmentString segmentString0, int v) {
        if(hotPixel0.Wwwwwwwwwwwwwwwwwwwwwwwwww(segmentString0.getCoordinate(v), segmentString0.getCoordinate(v + 1))) {
            segmentString0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hotPixel0.getCoordinate(), v);
            return true;
        }
        return false;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0, Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, LineIntersector lineIntersector0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, lineIntersector0));
        this.Wwwwwwwwwwww(collection0);
    }

    @Override  // com.vividsolutions.jts.noding.Noder
    public Collection cIY() {
    }
}

