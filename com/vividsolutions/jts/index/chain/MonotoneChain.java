package com.vividsolutions.jts.index.chain;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.LineSegment;

public class MonotoneChain {
    private Object context;
    private int end;
    private Coordinate[] iBu;
    private Envelope iDu;
    private int id;
    private int start;

    public MonotoneChain(Coordinate[] arr_coordinate, int v, int v1, Object object0) {
        this.iDu = null;
        this.context = null;
        this.iBu = arr_coordinate;
        this.start = v;
        this.end = v1;
        this.context = object0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, MonotoneChain monotoneChain0, int v2, int v3, MonotoneChainOverlapAction monotoneChainOverlapAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, int v, int v1, MonotoneChainSelectAction monotoneChainSelectAction0) {
        monotoneChainSelectAction0.iEU.init(this.iBu[v], this.iBu[v1]);
        if(v1 - v == 1) {
            monotoneChainSelectAction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v);
            return;
        }
        if(!envelope0.intersects(monotoneChainSelectAction0.iEU)) {
            return;
        }
        int v2 = (v + v1) / 2;
        if(v < v2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(envelope0, v, v2, monotoneChainSelectAction0);
        }
        if(v2 < v1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(envelope0, v2, v1, monotoneChainSelectAction0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LineSegment lineSegment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, MonotoneChainSelectAction monotoneChainSelectAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MonotoneChain monotoneChain0, MonotoneChainOverlapAction monotoneChainOverlapAction0) {
    }

    public Envelope cGH() {
    }

    public Object getContext() {
    }

    public Coordinate[] getCoordinates() {
    }

    public int getEndIndex() {
    }

    public int getId() {
        return this.id;
    }

    public int getStartIndex() {
        return this.start;
    }

    public void setId(int v) {
    }
}

