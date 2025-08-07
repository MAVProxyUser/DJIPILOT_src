package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.MultiLineString;

public class LocationIndexedLine {
    private Geometry iGb;

    public LocationIndexedLine(Geometry geometry0) {
        this.iGb = geometry0;
        this.cIP();
    }

    public LinearLocation[] Wwwww(Geometry geometry0) {
    }

    public LinearLocation Wwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public LinearLocation Wwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public LinearLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0, LinearLocation linearLocation1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0) {
    }

    public Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0) {
    }

    private void cIP() {
        if(!(this.iGb instanceof LineString) && !(this.iGb instanceof MultiLineString)) {
            throw new IllegalArgumentException("Input geometry must be linear");
        }
    }

    public LinearLocation cIQ() {
    }

    public LinearLocation cIR() {
    }
}

