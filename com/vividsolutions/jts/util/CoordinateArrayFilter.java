package com.vividsolutions.jts.util;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateFilter;

public class CoordinateArrayFilter implements CoordinateFilter {
    Coordinate[] iBu;
    int n;

    public CoordinateArrayFilter(int v) {
        this.iBu = null;
        this.n = 0;
        this.iBu = new Coordinate[v];
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateFilter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
        int v = this.n;
        this.n = v + 1;
        this.iBu[v] = coordinate0;
    }

    public Coordinate[] getCoordinates() {
        return this.iBu;
    }
}

