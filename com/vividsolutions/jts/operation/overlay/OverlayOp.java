package com.vividsolutions.jts.operation.overlay;

import com.vividsolutions.jts.algorithm.PointLocator;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geomgraph.Depth;
import com.vividsolutions.jts.geomgraph.DirectedEdgeStar;
import com.vividsolutions.jts.geomgraph.Edge;
import com.vividsolutions.jts.geomgraph.EdgeList;
import com.vividsolutions.jts.geomgraph.Label;
import com.vividsolutions.jts.geomgraph.Node;
import com.vividsolutions.jts.geomgraph.PlanarGraph;
import com.vividsolutions.jts.operation.GeometryGraphOperation;
import com.vividsolutions.jts.util.Assert;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OverlayOp extends GeometryGraphOperation {
    private GeometryFactory iGc;
    private EdgeList iHA;
    private PlanarGraph iHz;
    private List iIG;
    public static final int iIH;
    public static final int iII;
    public static final int iIJ;
    public static final int iIK;
    private Geometry iIL;
    private List iIM;
    private List iIN;
    private final PointLocator iIn;

    public OverlayOp(Geometry geometry0, Geometry geometry1) {
    }

    public Geometry Ej(int v) {
    }

    private void Ek(int v) {
    }

    private void El(int v) {
    }

    private void Em(int v) {
    }

    public static boolean Illllllllllllllllllllllllllll(int v, int v1, int v2) {
        if(v == 1) {
            v = 0;
        }
        if(v1 == 1) {
            v1 = 0;
        }
        switch(v2) {
            case 1: {
                return v == 0 && v1 == 0;
            }
            case 2: {
                return v == 0 || v1 == 0;
            }
            case 3: {
                return v == 0 && v1 != 0;
            }
            case 4: {
                return v == 0 && v1 != 0 || v != 0 && v1 == 0;
            }
            default: {
                return false;
            }
        }
    }

    public boolean Wwwwwwwwww(Coordinate coordinate0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, this.iIM);
    }

    public boolean Wwwwwwwwwww(Coordinate coordinate0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
        Edge edge1 = this.iHA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0);
        if(edge1 != null) {
            Label label0 = edge1.cGz();
            Label label1 = edge0.cGz();
            if(!edge1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0)) {
                label1 = new Label(edge0.cGz());
                label1.cHn();
            }
            Depth depth0 = edge1.cGI();
            if(depth0.isNull()) {
                depth0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(label0);
            }
            depth0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(label1);
            label0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(label1);
            return;
        }
        this.iHA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0, int v) {
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1, int v) {
    }

    private Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, List list2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, List list0) {
    }

    private void cGC() {
    }

    public PlanarGraph cJY() {
    }

    private void cJZ() {
        Iterator iterator0 = this.iHA.iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Label label0 = ((Edge)object0).cGz();
            Depth depth0 = ((Edge)object0).cGI();
            if(depth0.isNull()) {
                continue;
            }
            depth0.normalize();
            int v = 0;
            while(true) {
                if(v >= 2) {
                    continue label_1;
                }
                if(!label0.isNull(v) && (label0.cHp()) && !depth0.isNull(v)) {
                    if(depth0.Dp(v) == 0) {
                        label0.DC(v);
                    }
                    else {
                        Assert.Wwwwwww(((boolean)(depth0.isNull(v, 1) ^ 1)), "depth of LEFT side has not been initialized");
                        label0.Kkk(v, 1, depth0.bm(v, 1));
                        Assert.Wwwwwww(((boolean)(1 ^ depth0.isNull(v, 2))), "depth of RIGHT side has not been initialized");
                        label0.Kkk(v, 2, depth0.bm(v, 2));
                    }
                }
                ++v;
            }
        }
    }

    private void cKa() {
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = this.iHA.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Edge edge0 = (Edge)object0;
            if(!edge0.T()) {
                continue;
            }
            iterator0.remove();
            arrayList0.add(edge0.cGM());
        }
        this.iHA.addAll(arrayList0);
    }

    private void cKb() {
    }

    private void cKc() {
        for(Object object0: this.iHz.cHv()) {
            Label label0 = ((DirectedEdgeStar)((Node)object0).cHq()).cGz();
            ((Node)object0).cGz().Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(label0);
        }
    }

    private void cKd() {
    }

    private void cKe() {
    }

    private void eu(List list0) {
    }
}

