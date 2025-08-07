package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineSegment;

class LocationIndexOfPoint {
    private Geometry iGb;

    public LocationIndexOfPoint(Geometry geometry0) {
    }

    public LinearLocation Wwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    private LinearLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, LinearLocation linearLocation0) {
        Coordinate coordinate1 = coordinate0;
        LineSegment lineSegment0 = new LineSegment();
        LinearIterator linearIterator0 = new LinearIterator(this.iGb);
        int v = 0;
        double f = -1.0;
        double f1 = 1.797693E+308;
        int v1 = 0;
        while(linearIterator0.hasNext()) {
            if(!linearIterator0.cII()) {
                lineSegment0.p0 = linearIterator0.cIL();
                lineSegment0.p1 = linearIterator0.cIM();
                double f2 = lineSegment0.distance(coordinate1);
                double f3 = LocationIndexOfPoint.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineSegment0, coordinate1);
                int v2 = linearIterator0.getComponentIndex();
                int v3 = linearIterator0.cIJ();
                if(((f2 < f1)) && (linearLocation0 == null || linearLocation0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, v3, f3) < 0)) {
                    v1 = v3;
                    v = v2;
                    f1 = f2;
                    f = f3;
                }
            }
            linearIterator0.next();
            coordinate1 = coordinate0;
        }
        return new LinearLocation(v, v1, f);
    }

    public static LinearLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Coordinate coordinate0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0, Coordinate coordinate0) {
    }

    public LinearLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, LinearLocation linearLocation0) {
    }
}

