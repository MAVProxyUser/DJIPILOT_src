package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.geom.Coordinate;
import java.util.Collection;

public class ScaledNoder implements Noder {
    private Noder iGK;
    private double iGL;
    private double iGM;
    private double iGN;
    private boolean iGO;

    public ScaledNoder(Noder noder0, double f) {
        this(noder0, f, 0.0, 0.0);
    }

    public ScaledNoder(Noder noder0, double f, double f1, double f2) {
    }

    private void Wwwww(Coordinate[] arr_coordinate) {
    }

    private Coordinate[] Wwwwww(Coordinate[] arr_coordinate) {
    }

    private void Wwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    private Collection Wwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    @Override  // com.vividsolutions.jts.noding.Noder
    public void Wwwwwwwwwwwwwwwwwwww(Collection collection0) {
        if(this.iGO) {
            collection0 = this.Wwwwwwwwwwwwwwwwwww(collection0);
        }
        this.iGK.Wwwwwwwwwwwwwwwwwwww(collection0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScaledNoder scaledNoder0, Coordinate[] arr_coordinate) {
    }

    static Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScaledNoder scaledNoder0, Coordinate[] arr_coordinate) {
    }

    @Override  // com.vividsolutions.jts.noding.Noder
    public Collection cIY() {
        Collection collection0 = this.iGK.cIY();
        if(this.iGO) {
            this.Wwwwwwwwwwwwwwwwww(collection0);
        }
        return collection0;
    }

    public boolean cJf() {
        return this.iGL == 1.0;
    }
}

