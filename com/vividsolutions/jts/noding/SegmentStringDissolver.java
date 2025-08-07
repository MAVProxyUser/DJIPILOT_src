package com.vividsolutions.jts.noding;

import java.util.Collection;
import java.util.Map;

public class SegmentStringDissolver {
    public interface SegmentStringMerger {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString arg1, SegmentString arg2, boolean arg3);
    }

    private SegmentStringMerger iGT;
    private Map iGU;

    public SegmentStringDissolver() {
    }

    public SegmentStringDissolver(SegmentStringMerger segmentStringDissolver$SegmentStringMerger0) {
    }

    public void Wwwwwwwwwwwwwww(Collection collection0) {
        for(Object object0: collection0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SegmentString)object0));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0) {
    }

    private SegmentString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OrientedCoordinateArray orientedCoordinateArray0, SegmentString segmentString0) {
        return (SegmentString)this.iGU.get(orientedCoordinateArray0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OrientedCoordinateArray orientedCoordinateArray0, SegmentString segmentString0) {
    }

    public Collection cJk() {
        return this.iGU.values();
    }
}

