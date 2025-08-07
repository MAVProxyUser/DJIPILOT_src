package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.GeometryCollectionIterator;
import com.vividsolutions.jts.geom.Polygon;

public class SimplePointInAreaLocator {
    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Geometry geometry0) {
        if((geometry0 instanceof Polygon)) {
            return SimplePointInAreaLocator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, ((Polygon)geometry0));
        }
        if((geometry0 instanceof GeometryCollection)) {
            GeometryCollectionIterator geometryCollectionIterator0 = new GeometryCollectionIterator(((GeometryCollection)geometry0));
            while(geometryCollectionIterator0.hasNext()) {
                Object object0 = geometryCollectionIterator0.next();
                Geometry geometry1 = (Geometry)object0;
                if(geometry1 == geometry0 || !SimplePointInAreaLocator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, geometry1)) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Geometry geometry0) {
        if(geometry0.isEmpty()) {
            return 2;
        }
        return SimplePointInAreaLocator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, geometry0) ? 0 : 2;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Polygon polygon0) {
    }
}

