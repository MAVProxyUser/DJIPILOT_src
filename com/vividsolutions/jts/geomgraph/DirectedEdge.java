package com.vividsolutions.jts.geomgraph;

import java.io.PrintStream;

public class DirectedEdge extends EdgeEnd {
    protected boolean iDh;
    private boolean iDi;
    private boolean iDj;
    private DirectedEdge iDk;
    private DirectedEdge iDl;
    private DirectedEdge iDm;
    private EdgeRing iDn;
    private EdgeRing iDo;
    private int[] iDp;

    public DirectedEdge(Edge edge0, boolean z) {
        super(edge0);
        this.iDi = false;
        this.iDj = false;
        this.iDp = new int[]{0, -999, -999};
        this.iDh = z;
        if(z) {
            this.init(edge0.getCoordinate(0), edge0.getCoordinate(1));
        }
        else {
            int v = edge0.getNumPoints() - 1;
            this.init(edge0.getCoordinate(v), edge0.getCoordinate(v - 1));
        }
        this.cGy();
    }

    public int Dq(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printStream0);
        printStream0.print(" ");
        if(this.iDh) {
            this.iDA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printStream0);
            return;
        }
        this.iDA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printStream0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
        this.iDm = directedEdge0;
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEnd
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
        this.iDl = directedEdge0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
        this.iDk = directedEdge0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
    }

    public static int bn(int v, int v1) {
        if(v == 2 && v1 == 0) {
            return 1;
        }
        return v != 0 || v1 != 2 ? 0 : -1;
    }

    public void bo(int v, int v1) {
    }

    public void bp(int v, int v1) {
        int v2 = this.iDh ? this.cGm().cGr() : -this.cGm().cGr();
        this.bo(v, v1);
        this.bo(Position.DF(v), v2 * (v == 1 ? -1 : 1) + v1);
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEnd
    public Edge cGm() {
    }

    public boolean cGn() {
    }

    public boolean cGo() {
    }

    public EdgeRing cGp() {
    }

    public EdgeRing cGq() {
    }

    public int cGr() {
    }

    public DirectedEdge cGs() {
    }

    public boolean cGt() {
    }

    public DirectedEdge cGu() {
    }

    public DirectedEdge cGv() {
    }

    public boolean cGw() {
    }

    public boolean cGx() {
    }

    private void cGy() {
    }

    public void oR(boolean z) {
    }

    public void oS(boolean z) {
        this.iDj = z;
    }

    public void oT(boolean z) {
    }
}

