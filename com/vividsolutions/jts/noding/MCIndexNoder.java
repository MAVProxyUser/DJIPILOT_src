package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.index.SpatialIndex;
import com.vividsolutions.jts.index.chain.MonotoneChain;
import com.vividsolutions.jts.index.chain.MonotoneChainOverlapAction;
import java.util.Collection;
import java.util.List;

public class MCIndexNoder extends SinglePassNoder {
    public class SegmentOverlapAction extends MonotoneChainOverlapAction {
        private SegmentIntersector iGB;
        private final MCIndexNoder iGC;

        public SegmentOverlapAction(MCIndexNoder mCIndexNoder0, SegmentIntersector segmentIntersector0) {
        }

        @Override  // com.vividsolutions.jts.index.chain.MonotoneChainOverlapAction
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MonotoneChain monotoneChain0, int v, MonotoneChain monotoneChain1, int v1) {
        }
    }

    private SpatialIndex iDM;
    private int iEE;
    private int iGA;
    private Collection iGx;
    private List iGz;

    @Override  // com.vividsolutions.jts.noding.SinglePassNoder
    public void Wwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentString segmentString0) {
    }

    @Override  // com.vividsolutions.jts.noding.SinglePassNoder
    public Collection cIY() {
    }

    public List cIZ() {
    }

    public SpatialIndex cJa() {
    }

    private void cJb() {
    }
}

