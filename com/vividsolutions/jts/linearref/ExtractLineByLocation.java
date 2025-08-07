package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateList;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;

class ExtractLineByLocation {
    private Geometry iGa;

    public ExtractLineByLocation(Geometry geometry0) {
    }

    private Geometry Wwwwwwwwwwwww(Geometry geometry0) {
    }

    private Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0, LinearLocation linearLocation1) {
    }

    private LineString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0, LinearLocation linearLocation1) {
        Coordinate[] arr_coordinate = this.iGa.getCoordinates();
        CoordinateList coordinateList0 = new CoordinateList();
        int v = linearLocation0.cIN() > 0.0 ? linearLocation0.getSegmentIndex() + 1 : linearLocation0.getSegmentIndex();
        int v1 = linearLocation1.cIN() == 1.0 ? linearLocation1.getSegmentIndex() + 1 : linearLocation1.getSegmentIndex();
        if(v1 >= arr_coordinate.length) {
            v1 = arr_coordinate.length - 1;
        }
        if(!linearLocation0.cIO()) {
            coordinateList0.add(linearLocation0.Wwwwwww(this.iGa));
        }
        while(v <= v1) {
            coordinateList0.add(arr_coordinate[v]);
            ++v;
        }
        if(!linearLocation1.cIO()) {
            coordinateList0.add(linearLocation1.Wwwwwww(this.iGa));
        }
        if(coordinateList0.size() <= 0) {
            coordinateList0.add(linearLocation0.Wwwwwww(this.iGa));
        }
        Coordinate[] arr_coordinate1 = coordinateList0.toCoordinateArray();
        if(arr_coordinate1.length <= 1) {
            arr_coordinate1 = new Coordinate[]{arr_coordinate1[0], arr_coordinate1[0]};
        }
        return this.iGa.getFactory().createLineString(arr_coordinate1);
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, LinearLocation linearLocation0, LinearLocation linearLocation1) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0, LinearLocation linearLocation1) {
    }
}

