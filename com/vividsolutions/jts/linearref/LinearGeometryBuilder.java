package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateList;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import java.util.ArrayList;
import java.util.List;

public class LinearGeometryBuilder {
    private List iDb;
    private GeometryFactory iGc;
    private CoordinateList iGd;
    private boolean iGe;
    private boolean iGf;
    private Coordinate iGg;

    public LinearGeometryBuilder(GeometryFactory geometryFactory0) {
        this.iDb = new ArrayList();
        this.iGd = null;
        this.iGe = false;
        this.iGf = false;
        this.iGg = null;
        this.iGc = geometryFactory0;
    }

    private Coordinate[] Wwwwwwww(Coordinate[] arr_coordinate) {
        return arr_coordinate.length < 2 ? new Coordinate[]{arr_coordinate[0], arr_coordinate[0]} : arr_coordinate;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public void add(Coordinate coordinate0, boolean z) {
    }

    public Geometry cHh() {
    }

    public Coordinate cIF() {
    }

    public void cIG() {
        CoordinateList coordinateList0 = this.iGd;
        if(coordinateList0 == null) {
            return;
        }
        LineString lineString0 = null;
        if((this.iGe) && coordinateList0.size() < 2) {
            this.iGd = null;
            return;
        }
        Coordinate[] arr_coordinate = this.iGd.toCoordinateArray();
        if(this.iGf) {
            arr_coordinate = this.Wwwwwwww(arr_coordinate);
        }
        this.iGd = null;
        try {
            lineString0 = this.iGc.createLineString(arr_coordinate);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            if(!this.iGe) {
                throw illegalArgumentException0;
            }
        }
        if(lineString0 != null) {
            this.iDb.add(lineString0);
        }
    }

    public void oW(boolean z) {
    }

    public void oX(boolean z) {
    }
}

