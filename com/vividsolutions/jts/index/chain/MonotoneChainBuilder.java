package com.vividsolutions.jts.index.chain;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geomgraph.Quadrant;
import java.util.ArrayList;
import java.util.List;

public class MonotoneChainBuilder {
    public static List Wwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    public static int[] Wwwwwwwwwww(Coordinate[] arr_coordinate) {
        ArrayList arrayList0 = new ArrayList();
        int v = 0;
        arrayList0.add(new Integer(0));
        do {
            v = MonotoneChainBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate, v);
            arrayList0.add(new Integer(v));
        }
        while(v < arr_coordinate.length - 1);
        return MonotoneChainBuilder.ej(arrayList0);
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, int v) {
        int v1 = v + 1;
        int v2 = Quadrant.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate[v], arr_coordinate[v1]);
        while(v1 < arr_coordinate.length && Quadrant.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate[v1 - 1], arr_coordinate[v1]) == v2) {
            ++v1;
        }
        return v1 - 1;
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, Object object0) {
    }

    public static int[] ej(List list0) {
    }
}

