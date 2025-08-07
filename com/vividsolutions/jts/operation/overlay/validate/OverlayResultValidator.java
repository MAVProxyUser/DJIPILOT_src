package com.vividsolutions.jts.operation.overlay.validate;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import java.util.List;

public class OverlayResultValidator {
    private static final double TOLERANCE;
    private int[] iEl;
    private double iIW;
    private Geometry[] iIl;
    private FuzzyPointLocator[] iJa;
    private Coordinate iJb;
    private List iJc;

    public OverlayResultValidator(Geometry geometry0, Geometry geometry1, Geometry geometry2) {
    }

    private boolean Eo(int v) {
    }

    private void Kkkkkkkkkkkkkkkkkk(Geometry geometry0) {
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Coordinate coordinate0) {
        int[] arr_v = this.iEl;
        arr_v[0] = this.iJa[0].Wwwwwwwww(coordinate0);
        int[] arr_v1 = this.iEl;
        arr_v1[1] = this.iJa[1].Wwwwwwwww(coordinate0);
        int[] arr_v2 = this.iEl;
        arr_v2[2] = this.iJa[2].Wwwwwwwww(coordinate0);
        return OverlayResultValidator.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.iEl, 1) ? true : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.iEl);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1, int v, Geometry geometry2) {
    }

    public Coordinate cKh() {
    }

    public boolean isValid(int v) {
    }
}

