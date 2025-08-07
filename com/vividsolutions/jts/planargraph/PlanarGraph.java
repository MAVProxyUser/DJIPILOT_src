package com.vividsolutions.jts.planargraph;

import com.vividsolutions.jts.geom.Coordinate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public abstract class PlanarGraph {
    protected Set iKs;
    protected Set iKt;
    protected NodeMap iKu;

    public List Eu(int v) {
    }

    public Node Www(Coordinate coordinate0) {
        return this.iKu.Wwww(coordinate0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
        this.iKs.add(edge0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0.Et(0));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edge0.Et(1));
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public Collection cHv() {
    }

    public Iterator cKW() {
    }

    public Iterator cKX() {
    }

    public Collection cKY() {
        return this.iKs;
    }

    public Iterator nodeIterator() {
        return this.iKu.iterator();
    }
}

