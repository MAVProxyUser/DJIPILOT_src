package com.vividsolutions.jts.operation.polygonize;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryComponentFilter;
import com.vividsolutions.jts.geom.LineString;
import java.util.Collection;
import java.util.List;

public class Polygonizer {
    class LineStringAdder implements GeometryComponentFilter {
        private final Polygonizer iJq;

        private LineStringAdder(Polygonizer polygonizer0) {
        }

        LineStringAdder(Polygonizer.1 polygonizer$10) {
        }

        @Override  // com.vividsolutions.jts.geom.GeometryComponentFilter
        public void Wwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        }
    }

    protected List iIO;
    private LineStringAdder iJj;
    protected PolygonizeGraph iJk;
    protected Collection iJl;
    protected List iJm;
    protected List iJn;
    protected List iJo;
    protected List iJp;

    public void Wwwwwwwwwww(Collection collection0) {
    }

    private static void Wwwwwwwwwwwwwww(List list0, List list1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, List list2) {
        for(Object object0: list0) {
            EdgeRing edgeRing0 = (EdgeRing)object0;
            if(edgeRing0.isValid()) {
                list1.add(edgeRing0);
                continue;
            }
            list2.add(edgeRing0.cKk());
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygonizer polygonizer0, LineString lineString0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    public Collection cKt() {
    }

    public Collection cKu() {
        this.cKx();
        return this.iJl;
    }

    public Collection cKv() {
        this.cKx();
        return this.iJm;
    }

    public Collection cKw() {
    }

    private void cKx() {
    }

    private void ey(List list0) {
    }
}

