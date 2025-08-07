package com.vividsolutions.jts.index.sweepline;

import java.util.List;

public class SweepLineIndex {
    List events;
    private int iEE;
    private boolean iFs;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SweepLineInterval sweepLineInterval0, SweepLineOverlapAction sweepLineOverlapAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SweepLineInterval sweepLineInterval0) {
        SweepLineEvent sweepLineEvent0 = new SweepLineEvent(sweepLineInterval0.getMin(), null, sweepLineInterval0);
        this.events.add(sweepLineEvent0);
        this.events.add(new SweepLineEvent(sweepLineInterval0.getMax(), sweepLineEvent0, sweepLineInterval0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SweepLineOverlapAction sweepLineOverlapAction0) {
    }

    private void cFM() {
    }
}

