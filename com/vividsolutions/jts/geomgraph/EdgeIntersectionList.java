package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.geom.Coordinate;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class EdgeIntersectionList {
    Edge iDA;
    private Map iDK;

    public EdgeIntersectionList(Edge edge0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
        for(Object object0: this) {
            if(!((EdgeIntersection)object0).iDI.equals(coordinate0)) {
                continue;
            }
            return true;
        }
        return false;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
        printStream0.println("Intersections:");
        for(Object object0: this) {
            ((EdgeIntersection)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printStream0);
        }
    }

    Edge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeIntersection edgeIntersection0, EdgeIntersection edgeIntersection1) {
    }

    public EdgeIntersection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, int v, double f) {
    }

    public void cGU() {
    }

    public void eg(List list0) {
    }

    public Iterator iterator() {
    }
}

