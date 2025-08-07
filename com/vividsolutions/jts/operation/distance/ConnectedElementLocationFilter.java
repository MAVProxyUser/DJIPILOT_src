package com.vividsolutions.jts.operation.distance;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFilter;
import java.util.ArrayList;
import java.util.List;

public class ConnectedElementLocationFilter implements GeometryFilter {
    private List ifT;

    ConnectedElementLocationFilter(List list0) {
    }

    public static List Www(Geometry geometry0) {
        List list0 = new ArrayList();
        geometry0.apply(new ConnectedElementLocationFilter(list0));
        return list0;
    }

    @Override  // com.vividsolutions.jts.geom.GeometryFilter
    public void Wwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }
}

