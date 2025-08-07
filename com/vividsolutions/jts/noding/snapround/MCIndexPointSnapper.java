package com.vividsolutions.jts.noding.snapround;

import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.index.SpatialIndex;
import com.vividsolutions.jts.index.chain.MonotoneChain;
import com.vividsolutions.jts.index.chain.MonotoneChainSelectAction;
import com.vividsolutions.jts.index.strtree.STRtree;
import com.vividsolutions.jts.noding.SegmentString;
import java.util.Collection;

public class MCIndexPointSnapper {
    public class HotPixelSnapAction extends MonotoneChainSelectAction {
        private int iGk;
        private final MCIndexPointSnapper iHh;
        private HotPixel iHi;
        private SegmentString iHj;
        private boolean iHk;

        public HotPixelSnapAction(MCIndexPointSnapper mCIndexPointSnapper0, HotPixel hotPixel0, SegmentString segmentString0, int v) {
        }

        @Override  // com.vividsolutions.jts.index.chain.MonotoneChainSelectAction
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MonotoneChain monotoneChain0, int v) {
        }

        public boolean cJm() {
        }
    }

    public static int iHc;
    private Collection iHd;
    private STRtree iHe;

    static {
    }

    public MCIndexPointSnapper(Collection collection0, SpatialIndex spatialIndex0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotPixel hotPixel0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotPixel hotPixel0, SegmentString segmentString0, int v) {
        Envelope envelope0 = hotPixel0.cJl();
        HotPixelSnapAction mCIndexPointSnapper$HotPixelSnapAction0 = new HotPixelSnapAction(this, hotPixel0, segmentString0, v);
        this.iHe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(envelope0, new MCIndexPointSnapper.1(this, envelope0, mCIndexPointSnapper$HotPixelSnapAction0));
        return mCIndexPointSnapper$HotPixelSnapAction0.cJm();
    }
}

