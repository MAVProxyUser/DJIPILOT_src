package com.vividsolutions.jts.operation.polygonize;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.planargraph.Node;
import com.vividsolutions.jts.planargraph.PlanarGraph;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

class PolygonizeGraph extends PlanarGraph {
    private GeometryFactory factory;

    public PolygonizeGraph(GeometryFactory geometryFactory0) {
    }

    private static List Wwwwwwwww(Collection collection0) {
    }

    private Node Wwwwwwwwwwww(Coordinate coordinate0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
        Iterator iterator0 = node0.cKV().cGS().iterator();
        PolygonizeDirectedEdge polygonizeDirectedEdge0 = null;
        PolygonizeDirectedEdge polygonizeDirectedEdge1 = null;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            PolygonizeDirectedEdge polygonizeDirectedEdge2 = (PolygonizeDirectedEdge)object0;
            if(polygonizeDirectedEdge2.isMarked()) {
                continue;
            }
            if(polygonizeDirectedEdge1 == null) {
                polygonizeDirectedEdge1 = polygonizeDirectedEdge2;
            }
            if(polygonizeDirectedEdge0 != null) {
                ((PolygonizeDirectedEdge)polygonizeDirectedEdge0.cKT()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polygonizeDirectedEdge2);
            }
            polygonizeDirectedEdge0 = polygonizeDirectedEdge2;
        }
        if(polygonizeDirectedEdge0 != null) {
            ((PolygonizeDirectedEdge)polygonizeDirectedEdge0.cKT()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polygonizeDirectedEdge1);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    private EdgeRing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonizeDirectedEdge polygonizeDirectedEdge0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonizeDirectedEdge polygonizeDirectedEdge0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, long v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, long v) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonizeDirectedEdge polygonizeDirectedEdge0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, long v) {
    }

    private void cKp() {
        Iterator iterator0 = this.nodeIterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            PolygonizeGraph.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Node)object0));
        }
    }

    public List cKq() {
    }

    public List cKr() {
        this.cKp();
        PolygonizeGraph.Wwwwwwwww(this.iKt);
        List list0 = new ArrayList();
        for(Object object0: this.iKt) {
            PolygonizeDirectedEdge polygonizeDirectedEdge0 = (PolygonizeDirectedEdge)object0;
            if(polygonizeDirectedEdge0.isMarked()) {
                continue;
            }
            PolygonizeDirectedEdge polygonizeDirectedEdge1 = (PolygonizeDirectedEdge)polygonizeDirectedEdge0.cKT();
            if(polygonizeDirectedEdge0.cKm() != polygonizeDirectedEdge1.cKm()) {
                continue;
            }
            polygonizeDirectedEdge0.pb(true);
            polygonizeDirectedEdge1.pb(true);
            list0.add(((PolygonizeEdge)polygonizeDirectedEdge0.cKN()).cIK());
        }
        return list0;
    }

    public Collection cKs() {
    }

    private void ex(List list0) {
        Iterator iterator0 = list0.iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            long v = ((PolygonizeDirectedEdge)object0).cKm();
            List list1 = PolygonizeGraph.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PolygonizeDirectedEdge)object0), v);
            if(list1 == null) {
                continue;
            }
            Iterator iterator1 = list1.iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_1;
                }
                Object object1 = iterator1.next();
                PolygonizeGraph.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Node)object1), v);
            }
        }
    }
}

