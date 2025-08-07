package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import java.io.PrintStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class PlanarGraph {
    protected List iDL;
    public static final CGAlgorithms iDU;
    protected NodeMap iEi;
    protected List iEj;

    static {
    }

    public PlanarGraph() {
    }

    public PlanarGraph(NodeFactory nodeFactory0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    public Node Wwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public Node Wwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    public EdgeEnd Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
        printStream0.println("Edges:");
        for(int v = 0; v < this.iDL.size(); ++v) {
            printStream0.println("edge " + v + ":");
            Edge edge0 = (Edge)this.iDL.get(v);
            edge0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printStream0);
            edge0.iDv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printStream0);
        }
    }

    public Edge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
    }

    public Edge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
        for(int v = 0; v < this.iDL.size(); ++v) {
            Edge edge0 = (Edge)this.iDL.get(v);
            Coordinate[] arr_coordinate = edge0.getCoordinates();
            if((coordinate0.equals(arr_coordinate[0])) && (coordinate1.equals(arr_coordinate[1]))) {
                return edge0;
            }
        }
        return null;
    }

    public Node Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Coordinate coordinate0) {
        Node node0 = this.iEi.Wwwwwwwwwwwwwwwwwwwwwww(coordinate0);
        if(node0 == null) {
            return false;
        }
        Label label0 = node0.cGz();
        return label0 != null && label0.Dx(v) == 1;
    }

    public void cGE() {
    }

    public void cGF() {
    }

    public Iterator cHs() {
    }

    public Collection cHt() {
        return this.iEj;
    }

    public Iterator cHu() {
    }

    public Collection cHv() {
        return this.iEi.values();
    }

    void eA(Object object0) {
    }

    public void ei(List list0) {
    }

    void ez(Object object0) {
    }
}

