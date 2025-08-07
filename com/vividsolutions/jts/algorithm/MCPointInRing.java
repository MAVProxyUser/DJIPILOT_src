package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.index.bintree.Bintree;
import com.vividsolutions.jts.index.bintree.Interval;
import com.vividsolutions.jts.index.chain.MonotoneChain;
import com.vividsolutions.jts.index.chain.MonotoneChainSelectAction;

public class MCPointInRing implements PointInRing {
    class MCSelecter extends MonotoneChainSelectAction {
        Coordinate iBW;
        private final MCPointInRing iBX;

        public MCSelecter(MCPointInRing mCPointInRing0, Coordinate coordinate0) {
        }

        @Override  // com.vividsolutions.jts.index.chain.MonotoneChainSelectAction
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0) {
        }
    }

    private LinearRing iBS;
    private Bintree iBT;
    private int iBU;
    private Interval iBV;

    public MCPointInRing(LinearRing linearRing0) {
    }

    @Override  // com.vividsolutions.jts.algorithm.PointInRing
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MCPointInRing mCPointInRing0, Coordinate coordinate0, LineSegment lineSegment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, LineSegment lineSegment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, MCSelecter mCPointInRing$MCSelecter0, MonotoneChain monotoneChain0) {
    }

    private void cFM() {
    }
}

