package com.vividsolutions.jts.index.quadtree;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;

public class Key {
    private Envelope iDu;
    private int level;
    private Coordinate pt;

    public Key(Envelope envelope0) {
        this.pt = new Coordinate();
        this.level = 0;
        this.iDu = null;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(envelope0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
        double f = envelope0.getWidth();
        double f1 = envelope0.getHeight();
        if(f <= f1) {
            f = f1;
        }
        return DoubleBits.IIllllll(f) + 1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Envelope envelope0) {
    }

    public Envelope cGH() {
    }

    public Coordinate cHM() {
        return this.pt;
    }

    public Coordinate cHN() {
    }

    public int getLevel() {
    }
}

