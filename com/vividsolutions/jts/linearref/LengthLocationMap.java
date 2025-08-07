package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;

public class LengthLocationMap {
    private Geometry iGb;

    public LengthLocationMap(Geometry geometry0) {
    }

    private LinearLocation O0000000(double f) {
    }

    public LinearLocation O00000000(double f) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, LinearLocation linearLocation0) {
    }

    public static LinearLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
        return new LengthLocationMap(geometry0).O00000000(f);
    }

    public double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0) {
        LinearIterator linearIterator0 = new LinearIterator(this.iGb);
        double f = 0.0;
        while(linearIterator0.hasNext()) {
            if(!linearIterator0.cII()) {
                Coordinate coordinate0 = linearIterator0.cIL();
                double f1 = linearIterator0.cIM().distance(coordinate0);
                if(linearLocation0.getComponentIndex() == linearIterator0.getComponentIndex() && linearLocation0.getSegmentIndex() == linearIterator0.cIJ()) {
                    return f + f1 * linearLocation0.cIN();
                }
                f += f1;
            }
            linearIterator0.next();
        }
        return f;
    }
}

