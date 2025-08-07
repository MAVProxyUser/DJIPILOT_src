package com.vividsolutions.jts.geom;

import java.util.ArrayList;
import java.util.Collection;

public class CoordinateList extends ArrayList {
    private static final Coordinate[] iCj;

    static {
    }

    public CoordinateList() {
    }

    public CoordinateList(Coordinate[] arr_coordinate) {
    }

    public CoordinateList(Coordinate[] arr_coordinate, boolean z) {
    }

    public void add(int v, Coordinate coordinate0, boolean z) {
        if(!z) {
            int v1 = this.size();
            if(v1 > 0) {
                if(v > 0 && (((Coordinate)this.get(v - 1)).equals2D(coordinate0))) {
                    return;
                }
                if(v < v1 && (((Coordinate)this.get(v)).equals2D(coordinate0))) {
                    return;
                }
            }
        }
        super.add(v, coordinate0);
    }

    public void add(Coordinate coordinate0, boolean z) {
    }

    public boolean add(Object object0, boolean z) {
    }

    public boolean add(Coordinate[] arr_coordinate, boolean z) {
    }

    public boolean add(Coordinate[] arr_coordinate, boolean z, boolean z1) {
        if(z1) {
            for(int v = 0; v < arr_coordinate.length; ++v) {
                this.add(arr_coordinate[v], z);
            }
        }
        else {
            for(int v1 = arr_coordinate.length - 1; v1 >= 0; --v1) {
                this.add(arr_coordinate[v1], z);
            }
        }
        return true;
    }

    public boolean addAll(Collection collection0, boolean z) {
    }

    @Override
    public Object clone() {
        Object object0 = (CoordinateList)super.clone();
        for(int v = 0; v < this.size(); ++v) {
            ((CoordinateList)object0).add(v, ((Coordinate)this.get(v)).clone());
        }
        return object0;
    }

    public void closeRing() {
    }

    public Coordinate getCoordinate(int v) {
    }

    public Coordinate[] toCoordinateArray() {
    }
}

