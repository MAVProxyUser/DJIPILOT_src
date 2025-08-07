package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.index.ItemVisitor;
import java.util.ArrayList;

class LineSegmentVisitor implements ItemVisitor {
    private LineSegment iKQ;
    private ArrayList items;

    public LineSegmentVisitor(LineSegment lineSegment0) {
        this.items = new ArrayList();
        this.iKQ = lineSegment0;
    }

    @Override  // com.vividsolutions.jts.index.ItemVisitor
    public void eB(Object object0) {
        if(Envelope.intersects(((LineSegment)object0).p0, ((LineSegment)object0).p1, this.iKQ.p0, this.iKQ.p1)) {
            this.items.add(object0);
        }
    }

    public ArrayList getItems() {
        return this.items;
    }
}

