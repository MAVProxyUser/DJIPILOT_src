package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.Polygon;
import java.util.ArrayList;
import java.util.List;

public abstract class EdgeRing {
    private LinearRing iBS;
    private List iDL;
    protected DirectedEdge iDO;
    private int iDP;
    private boolean iDQ;
    private EdgeRing iDR;
    private ArrayList iDS;
    protected GeometryFactory iDT;
    protected CGAlgorithms iDU;
    private List iDc;
    private Label iDr;

    public EdgeRing(DirectedEdge directedEdge0, GeometryFactory geometryFactory0, CGAlgorithms cGAlgorithms0) {
        this.iDP = -1;
        this.iDL = new ArrayList();
        this.iDc = new ArrayList();
        this.iDr = new Label(-1);
        this.iDS = new ArrayList();
        this.iDT = geometryFactory0;
        this.iDU = cGAlgorithms0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(directedEdge0);
        this.cHa();
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
        this.iDS.add(edgeRing0);
    }

    public abstract DirectedEdge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    public Polygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryFactory geometryFactory0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge arg1, EdgeRing arg2);

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0, boolean z, boolean z1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0, int v) {
    }

    public List cGS() {
    }

    public boolean cGW() {
    }

    public LinearRing cGX() {
    }

    public boolean cGY() {
    }

    public EdgeRing cGZ() {
    }

    public Label cGz() {
        return this.iDr;
    }

    public void cHa() {
        if(this.iBS != null) {
            return;
        }
        Coordinate[] arr_coordinate = new Coordinate[this.iDc.size()];
        for(int v = 0; v < this.iDc.size(); ++v) {
            arr_coordinate[v] = (Coordinate)this.iDc.get(v);
        }
        this.iBS = this.iDT.createLinearRing(arr_coordinate);
        this.iDQ = CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iBS.getCoordinates());
    }

    public int cHb() {
    }

    private void cHc() {
    }

    public void cHd() {
    }

    public Coordinate getCoordinate(int v) {
    }

    public boolean isIsolated() {
    }
}

