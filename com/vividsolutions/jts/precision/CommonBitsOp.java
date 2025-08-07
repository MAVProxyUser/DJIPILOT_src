package com.vividsolutions.jts.precision;

import com.vividsolutions.jts.geom.Geometry;

public class CommonBitsOp {
    private CommonBitsRemover iIT;
    private boolean iKB;

    public CommonBitsOp() {
        this(true);
    }

    public CommonBitsOp(boolean z) {
    }

    private Geometry Kkkkkkkkkkkkk(Geometry geometry0) {
    }

    private Geometry Kkkkkkkkkkkkkk(Geometry geometry0) {
    }

    private Geometry[] Wwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
        this.iIT = new CommonBitsRemover();
        this.iIT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0);
        this.iIT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry1);
        return new Geometry[]{this.iIT.Kkkkkkkkkkkkk(((Geometry)geometry0.clone())), this.iIT.Kkkkkkkkkkkkk(((Geometry)geometry1.clone()))};
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
        Geometry[] arr_geometry = this.Wwwwwwwwwwwwwwwwwwwwwwww(geometry0, geometry1);
        return this.Kkkkkkkkkkkkkk(arr_geometry[0].union(arr_geometry[1]));
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
        Geometry[] arr_geometry = this.Wwwwwwwwwwwwwwwwwwwwwwww(geometry0, geometry1);
        return this.Kkkkkkkkkkkkkk(arr_geometry[0].intersection(arr_geometry[1]));
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
    }
}

