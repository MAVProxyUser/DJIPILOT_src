package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.IntersectionMatrix;
import com.vividsolutions.jts.geomgraph.index.MonotoneChainEdge;
import java.io.PrintStream;

public class Edge extends GraphComponent {
    Coordinate[] iBu;
    private Envelope iDu;
    EdgeIntersectionList iDv;
    private MonotoneChainEdge iDw;
    private boolean iDx;
    private Depth iDy;
    private int iDz;
    private String name;

    public Edge(Coordinate[] arr_coordinate) {
    }

    public Edge(Coordinate[] arr_coordinate, Label label0) {
    }

    public void Dr(int v) {
        this.iDz = v;
    }

    public boolean T() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.GraphComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0, IntersectionMatrix intersectionMatrix0) {
        intersectionMatrix0.Kkkkkkk(label0.bm(0, 0), label0.bm(1, 0), 1);
        if(label0.cHp()) {
            intersectionMatrix0.Kkkkkkk(label0.bm(0, 1), label0.bm(1, 1), 2);
            intersectionMatrix0.Kkkkkkk(label0.bm(0, 2), label0.bm(1, 2), 2);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, int v, int v1) {
        for(int v2 = 0; v2 < lineIntersector0.cFI(); ++v2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineIntersector0, v, v1, v2);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, int v, int v1, int v2) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    public Envelope cGH() {
    }

    public Depth cGI() {
        return this.iDy;
    }

    public int cGJ() {
    }

    public EdgeIntersectionList cGK() {
    }

    public MonotoneChainEdge cGL() {
    }

    public Edge cGM() {
    }

    public int cGr() {
        return this.iDz;
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof Edge)) {
            return false;
        }
        Coordinate[] arr_coordinate = this.iBu;
        if(arr_coordinate.length != ((Edge)object0).iBu.length) {
            return false;
        }
        int v = arr_coordinate.length;
        int v2 = 1;
        int v3 = 1;
        for(int v1 = 0; true; ++v1) {
            Coordinate[] arr_coordinate1 = this.iBu;
            if(v1 >= arr_coordinate1.length) {
                return true;
            }
            if(!arr_coordinate1[v1].equals2D(((Edge)object0).iBu[v1])) {
                v2 = 0;
            }
            --v;
            if(!this.iBu[v1].equals2D(((Edge)object0).iBu[v])) {
                v3 = 0;
            }
            if(v2 == 0 && v3 == 0) {
                return false;
            }
        }
        return true;
    }

    @Override  // com.vividsolutions.jts.geomgraph.GraphComponent
    public Coordinate getCoordinate() {
        return this.iBu.length <= 0 ? null : this.iBu[0];
    }

    public Coordinate getCoordinate(int v) {
        return this.iBu[v];
    }

    public Coordinate[] getCoordinates() {
    }

    public int getNumPoints() {
    }

    public boolean isClosed() {
    }

    @Override  // com.vividsolutions.jts.geomgraph.GraphComponent
    public boolean isIsolated() {
        return this.iDx;
    }

    public void oU(boolean z) {
    }

    public void setName(String s) {
        this.name = s;
    }
}

