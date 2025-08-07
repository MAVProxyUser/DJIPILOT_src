package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.IntersectionMatrix;
import com.vividsolutions.jts.util.Assert;

public abstract class GraphComponent {
    private boolean iDi;
    private boolean iDj;
    protected Label iDr;
    private boolean iEd;
    private boolean iEe;

    public GraphComponent() {
        this.iDi = false;
        this.iEd = false;
        this.iEe = false;
        this.iDj = false;
    }

    public GraphComponent(Label label0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
        Assert.Wwwwwww(this.iDr.cHo() >= 2, "found partial label");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intersectionMatrix0);
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix arg1);

    public boolean cGn() {
    }

    public boolean cGo() {
    }

    public Label cGz() {
    }

    public boolean cHl() {
    }

    public boolean cHm() {
    }

    public abstract Coordinate getCoordinate();

    public abstract boolean isIsolated();

    public void oR(boolean z) {
        this.iDi = z;
    }

    public void oS(boolean z) {
    }

    public void oV(boolean z) {
    }
}

