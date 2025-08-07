package com.vividsolutions.jts.operation.predicate;

import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.util.ShortCircuitedGeometryVisitor;

class EnvelopeIntersectsVisitor extends ShortCircuitedGeometryVisitor {
    private Envelope iJs;
    private boolean iJu;

    public EnvelopeIntersectsVisitor(Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.geom.util.ShortCircuitedGeometryVisitor
    public void Wwwwwwwwwwwwwwwwww(Geometry geometry0) {
        Envelope envelope0 = geometry0.getEnvelopeInternal();
        if(!this.iJs.intersects(envelope0)) {
            return;
        }
        if(this.iJs.contains(envelope0)) {
            this.iJu = true;
            return;
        }
        if(((envelope0.getMinX() >= this.iJs.getMinX())) && ((envelope0.getMaxX() <= this.iJs.getMaxX()))) {
            this.iJu = true;
            return;
        }
        if(((envelope0.getMinY() >= this.iJs.getMinY())) && ((envelope0.getMaxY() <= this.iJs.getMaxY()))) {
            this.iJu = true;
        }
    }

    public boolean cKz() {
        return this.iJu;
    }

    @Override  // com.vividsolutions.jts.geom.util.ShortCircuitedGeometryVisitor
    public boolean isDone() {
    }
}

