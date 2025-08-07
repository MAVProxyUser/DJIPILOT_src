package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateList;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.util.Assert;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Stack;

public class ConvexHull {
    static class RadialComparator implements Comparator {
        private Coordinate iBF;

        public RadialComparator(Coordinate coordinate0) {
        }

        private static int Wwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private GeometryFactory iBD;
    private Coordinate[] iBE;

    public ConvexHull(Geometry geometry0) {
    }

    public ConvexHull(Coordinate[] arr_coordinate, GeometryFactory geometryFactory0) {
    }

    private Coordinate[] Wwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
        int v = 0;
        Assert.Kkkkkkkkkkkkkkkk(arr_coordinate[0], arr_coordinate[arr_coordinate.length - 1]);
        ArrayList arrayList0 = new ArrayList();
        Coordinate coordinate0 = null;
        while(v <= arr_coordinate.length - 2) {
            Coordinate coordinate1 = arr_coordinate[v];
            ++v;
            Coordinate coordinate2 = arr_coordinate[v];
            if((coordinate1.equals(coordinate2)) || coordinate0 != null && (this.Wwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, coordinate1, coordinate2))) {
                continue;
            }
            arrayList0.add(coordinate1);
            coordinate0 = coordinate1;
        }
        arrayList0.add(arr_coordinate[arr_coordinate.length - 1]);
        return (Coordinate[])arrayList0.toArray(new Coordinate[arrayList0.size()]);
    }

    private Geometry Wwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    private Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
        Coordinate[] arr_coordinate1 = this.Wwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate);
        CoordinateList coordinateList0 = new CoordinateList();
        coordinateList0.add(arr_coordinate1, false);
        if(coordinateList0.size() < 3) {
            return null;
        }
        coordinateList0.closeRing();
        return coordinateList0.toCoordinateArray();
    }

    private Stack Wwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private static Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    protected Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Stack stack0) {
    }

    public Geometry cFC() {
        Coordinate[] arr_coordinate = this.iBE;
        if(arr_coordinate.length == 0) {
            return this.iBD.createGeometryCollection(null);
        }
        switch(arr_coordinate.length) {
            case 1: {
                return this.iBD.createPoint(arr_coordinate[0]);
            }
            case 2: {
                return this.iBD.createLineString(arr_coordinate);
            }
            default: {
                if(arr_coordinate.length > 50) {
                    arr_coordinate = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate);
                }
                return this.Wwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate))));
            }
        }
    }
}

