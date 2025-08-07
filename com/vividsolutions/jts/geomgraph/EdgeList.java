package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.index.SpatialIndex;
import com.vividsolutions.jts.index.quadtree.Quadtree;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class EdgeList {
    private List iDL;
    private SpatialIndex iDM;

    public EdgeList() {
        this.iDL = new ArrayList();
        this.iDM = new Quadtree();
    }

    public Edge Dv(int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
        for(int v = 0; v < this.iDL.size(); ++v) {
            if(((Edge)this.iDL.get(v)).equals(edge0)) {
                return v;
            }
        }
        return -1;
    }

    public Edge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
        this.iDL.add(edge0);
        this.iDM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0.cGH(), edge0);
    }

    public void addAll(Collection collection0) {
    }

    public List cGS() {
    }

    public Iterator iterator() {
    }
}

