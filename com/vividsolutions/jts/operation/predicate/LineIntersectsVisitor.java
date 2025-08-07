package com.vividsolutions.jts.operation.predicate;

import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geom.util.ShortCircuitedGeometryVisitor;

class LineIntersectsVisitor extends ShortCircuitedGeometryVisitor {
    private CoordinateSequence iJr;
    private Envelope iJs;
    private boolean iJu;
    private Polygon iJv;

    public LineIntersectsVisitor(Polygon polygon0) {
    }

    private void Kkkkkkkkkkkkkkkkk(Geometry geometry0) {
    }

    @Override  // com.vividsolutions.jts.geom.util.ShortCircuitedGeometryVisitor
    public void Wwwwwwwwwwwwwwwwww(Geometry geometry0) {
        Envelope envelope0 = geometry0.getEnvelopeInternal();
        if(!this.iJs.intersects(envelope0)) {
            return;
        }
        if(geometry0.getNumPoints() > 200) {
            this.iJu = this.iJv.relate(geometry0).cFX();
            return;
        }
        this.Kkkkkkkkkkkkkkkkk(geometry0);
    }

    public boolean cKz() {
    }

    @Override  // com.vividsolutions.jts.geom.util.ShortCircuitedGeometryVisitor
    public boolean isDone() {
    }
}

