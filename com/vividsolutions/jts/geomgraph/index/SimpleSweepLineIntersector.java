package com.vividsolutions.jts.geomgraph.index;

import com.vividsolutions.jts.geomgraph.Edge;
import java.util.List;

public class SimpleSweepLineIntersector extends EdgeSetIntersector {
    List events;
    int iEE;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SweepLineEvent sweepLineEvent0, SegmentIntersector segmentIntersector0) {
        SweepLineSegment sweepLineSegment0 = (SweepLineSegment)sweepLineEvent0.getObject();
        while(v < v1) {
            SweepLineEvent sweepLineEvent1 = (SweepLineEvent)this.events.get(v);
            if(sweepLineEvent1.isInsert()) {
                SweepLineSegment sweepLineSegment1 = (SweepLineSegment)sweepLineEvent1.getObject();
                if(sweepLineEvent0.iEG == null || sweepLineEvent0.iEG != sweepLineEvent1.iEG) {
                    sweepLineSegment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sweepLineSegment1, segmentIntersector0);
                    ++this.iEE;
                }
            }
            ++v;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentIntersector segmentIntersector0) {
        this.iEE = 0;
        this.cHD();
        for(int v = 0; v < this.events.size(); ++v) {
            SweepLineEvent sweepLineEvent0 = (SweepLineEvent)this.events.get(v);
            if(sweepLineEvent0.isInsert()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, sweepLineEvent0.cHF(), sweepLineEvent0, segmentIntersector0);
            }
        }
    }

    @Override  // com.vividsolutions.jts.geomgraph.index.EdgeSetIntersector
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SegmentIntersector segmentIntersector0, boolean z) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.index.EdgeSetIntersector
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, SegmentIntersector segmentIntersector0) {
    }

    private void add(List list0) {
        for(Object object0: list0) {
            Edge edge0 = (Edge)object0;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0, edge0);
        }
    }

    private void cHD() {
    }
}

