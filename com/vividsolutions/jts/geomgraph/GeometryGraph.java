package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateArrays;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geomgraph.index.EdgeSetIntersector;
import com.vividsolutions.jts.geomgraph.index.SegmentIntersector;
import com.vividsolutions.jts.util.Assert;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GeometryGraph extends PlanarGraph {
    private Geometry iDV;
    private Map iDW;
    private BoundaryNodeRule iDX;
    private boolean iDY;
    private int iDZ;
    private Collection iEa;
    private boolean iEb;
    private Coordinate iEc;

    public GeometryGraph(int v, Geometry geometry0) {
        this(v, geometry0, BoundaryNodeRule.iBr);
    }

    public GeometryGraph(int v, Geometry geometry0, BoundaryNodeRule boundaryNodeRule0) {
        this.iDW = new HashMap();
        this.iDX = null;
        this.iDY = true;
        this.iEb = false;
        this.iEc = null;
        this.iDZ = v;
        this.iDV = geometry0;
        this.iDX = boundaryNodeRule0;
        if(geometry0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0);
        }
    }

    private void Dw(int v) {
        Iterator iterator0 = this.iDL.iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            int v1 = ((Edge)object0).cGz().Dx(v);
            Iterator iterator1 = ((Edge)object0).iDv.iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_1;
                }
                Object object1 = iterator1.next();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ((EdgeIntersection)object1).iDI, v1);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Coordinate coordinate0, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
        Coordinate[] arr_coordinate = CoordinateArrays.Wwwwwwwwwwwwwww(lineString0.getCoordinates());
        if(arr_coordinate.length < 2) {
            this.iEb = true;
            this.iEc = arr_coordinate[0];
            return;
        }
        Edge edge0 = new Edge(arr_coordinate, new Label(this.iDZ, 0));
        this.iDW.put(lineString0, edge0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0);
        Assert.Wwwwwww(arr_coordinate.length >= 2, "found LineString with single point");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iDZ, arr_coordinate[0]);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iDZ, arr_coordinate[arr_coordinate.length - 1]);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryNodeRule boundaryNodeRule0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Coordinate coordinate0) {
        Label label0 = this.iEi.Wwwwwwwwwwwwwwwwwwwwwwww(coordinate0).cGz();
        int v1 = (label0 == null ? -1 : label0.bm(v, 0)) == 1 ? 2 : 1;
        label0.bq(v, GeometryGraph.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iDX, v1));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Coordinate coordinate0, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public Edge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
    }

    public SegmentIntersector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, boolean z) {
        SegmentIntersector segmentIntersector0 = new SegmentIntersector(lineIntersector0, true, false);
        EdgeSetIntersector edgeSetIntersector0 = this.cHe();
        if(!z && (((this.iDV instanceof LinearRing)) || ((this.iDV instanceof Polygon)) || ((this.iDV instanceof MultiPolygon)))) {
            edgeSetIntersector0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iDL, segmentIntersector0, false);
        }
        else {
            edgeSetIntersector0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iDL, segmentIntersector0, true);
        }
        this.Dw(this.iDZ);
        return segmentIntersector0;
    }

    public SegmentIntersector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0, LineIntersector lineIntersector0, boolean z) {
    }

    private EdgeSetIntersector cHe() {
    }

    public boolean cHf() {
    }

    public Coordinate cHg() {
    }

    public Geometry cHh() {
    }

    public BoundaryNodeRule cHi() {
    }

    public Collection cHj() {
    }

    public Coordinate[] cHk() {
    }

    public void eh(List list0) {
        for(Object object0: this.iDL) {
            ((Edge)object0).iDv.eg(list0);
        }
    }
}

