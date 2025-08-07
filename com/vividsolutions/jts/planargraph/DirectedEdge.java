package com.vividsolutions.jts.planargraph;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import java.io.PrintStream;
import java.util.Collection;
import java.util.List;

public class DirectedEdge extends GraphComponent implements Comparable {
    protected int iDE;
    protected static final CGAlgorithms iDU;
    protected Edge iKh;
    protected Node iKi;
    protected Node iKj;
    protected DirectedEdge iKk;
    protected boolean iKl;
    protected double iKm;
    protected Coordinate p0;
    protected Coordinate p1;

    static {
        DirectedEdge.iDU = new CGAlgorithms();
    }

    public DirectedEdge(Node node0, Node node1, Coordinate coordinate0, boolean z) {
    }

    public static List Wwwwwww(Collection collection0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    public int cGO() {
    }

    public Edge cKN() {
    }

    public Coordinate cKO() {
    }

    public boolean cKP() {
    }

    public Node cKQ() {
    }

    public Node cKR() {
    }

    public double cKS() {
    }

    public DirectedEdge cKT() {
        return this.iKk;
    }

    @Override
    public int compareTo(Object object0) {
    }

    public Coordinate getCoordinate() {
    }

    @Override  // com.vividsolutions.jts.planargraph.GraphComponent
    public boolean isRemoved() {
        return this.iKh == null;
    }

    void remove() {
        this.iKk = null;
        this.iKh = null;
    }
}

