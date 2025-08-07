package com.vividsolutions.jts.index.strtree;

import com.vividsolutions.jts.geom.Envelope;
import java.util.Comparator;

class STRtree.1 implements Comparator {
    private final STRtree iFp;

    STRtree.1(STRtree sTRtree0) {
    }

    @Override
    public int compare(Object object0, Object object1) {
        Envelope envelope0 = (Envelope)((Boundable)object0).cHU();
        double f = STRtree.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iFp, envelope0);
        Envelope envelope1 = (Envelope)((Boundable)object1).cHU();
        double f1 = STRtree.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iFp, envelope1);
        return this.iFp.Illlllllllllllll(f, f1);
    }
}

