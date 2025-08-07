package com.vividsolutions.jts.geom.util;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;

public abstract class ShortCircuitedGeometryVisitor {
    private boolean iDe;

    protected abstract void Wwwwwwwwwwwwwwwwww(Geometry arg1);

    public void Wwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        for(int v = 0; v < geometry0.getNumGeometries() && !this.iDe; ++v) {
            Geometry geometry1 = geometry0.getGeometryN(v);
            if((geometry1 instanceof GeometryCollection)) {
                this.Wwwwwwwwwwwwwwwwwww(geometry1);
            }
            else {
                this.Wwwwwwwwwwwwwwwwww(geometry1);
                if(this.isDone()) {
                    this.iDe = true;
                    return;
                }
            }
        }
    }

    protected abstract boolean isDone();
}

