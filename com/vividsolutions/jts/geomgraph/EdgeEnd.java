package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.geom.Coordinate;
import java.io.PrintStream;

public class EdgeEnd implements Comparable {
    protected Edge iDA;
    private Node iDB;
    private double iDC;
    private double iDD;
    private int iDE;
    protected Label iDr;
    private Coordinate p0;
    private Coordinate p1;

    protected EdgeEnd(Edge edge0) {
    }

    public EdgeEnd(Edge edge0, Coordinate coordinate0, Coordinate coordinate1) {
    }

    public EdgeEnd(Edge edge0, Coordinate coordinate0, Coordinate coordinate1, Label label0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryNodeRule boundaryNodeRule0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    public Coordinate cGN() {
    }

    public int cGO() {
        return this.iDE;
    }

    public double cGP() {
    }

    public double cGQ() {
    }

    public Node cGR() {
    }

    public Edge cGm() {
        return this.iDA;
    }

    public Label cGz() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public Coordinate getCoordinate() {
    }

    protected void init(Coordinate coordinate0, Coordinate coordinate1) {
    }
}

