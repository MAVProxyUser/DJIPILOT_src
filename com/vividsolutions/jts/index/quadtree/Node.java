package com.vividsolutions.jts.index.quadtree;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;

public class Node extends NodeBase {
    private Envelope iDu;
    private Coordinate iFc;
    private int level;

    public Node(Envelope envelope0, int v) {
    }

    private Node DR(int v) {
    }

    private Node DS(int v) {
    }

    public NodeBase Wwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    public Node Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.index.quadtree.NodeBase
    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
        return this.iDu.intersects(envelope0);
    }

    public static Node Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
        Key key0 = new Key(envelope0);
        return new Node(key0.cGH(), key0.getLevel());
    }

    public static Node Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, Envelope envelope0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    public Envelope cGH() {
    }
}

