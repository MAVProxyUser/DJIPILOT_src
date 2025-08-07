package com.vividsolutions.jts.operation.buffer;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.geomgraph.Edge;
import com.vividsolutions.jts.geomgraph.EdgeList;
import com.vividsolutions.jts.geomgraph.Label;
import com.vividsolutions.jts.geomgraph.Node;
import com.vividsolutions.jts.geomgraph.PlanarGraph;
import com.vividsolutions.jts.noding.Noder;
import com.vividsolutions.jts.operation.overlay.PolygonBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BufferBuilder {
    private final CGAlgorithms iDU;
    private GeometryFactory iGc;
    private EdgeList iHA;
    private int iHv;
    private int iHw;
    private PrecisionModel iHx;
    private Noder iHy;
    private PlanarGraph iHz;

    public void Ec(int v) {
    }

    public void Ed(int v) {
        this.iHw = v;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    private Noder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
        Edge edge1 = this.iHA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0);
        if(edge1 != null) {
            Label label0 = edge1.cGz();
            Label label1 = edge0.cGz();
            if(!edge1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0)) {
                label1 = new Label(edge0.cGz());
                label1.cHn();
            }
            label0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(label1);
            edge1.Dr(edge1.cGr() + BufferBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(label1));
            return;
        }
        this.iHA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0);
        edge0.Dr(BufferBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0.cGz()));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlanarGraph planarGraph0) {
        List list0 = new ArrayList();
        for(Object object0: planarGraph0.cHv()) {
            Node node0 = (Node)object0;
            if(node0.cGo()) {
                continue;
            }
            BufferSubgraph bufferSubgraph0 = new BufferSubgraph(this.iDU);
            bufferSubgraph0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(node0);
            list0.add(bufferSubgraph0);
        }
        Collections.sort(list0, Collections.reverseOrder());
        return list0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, PrecisionModel precisionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, PolygonBuilder polygonBuilder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Noder noder0) {
    }
}

