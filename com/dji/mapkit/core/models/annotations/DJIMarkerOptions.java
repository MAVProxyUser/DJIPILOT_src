package com.dji.mapkit.core.models.annotations;

import android.graphics.PointF;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;

public class DJIMarkerOptions {
    private boolean gUL;
    private DJILatLng gUM;
    private PointF gUN;
    private DJIBitmapDescriptor gUO;
    private int gUP;
    private boolean gUQ;
    private boolean gUR;
    private boolean gUS;
    private float mRotation;
    private String mTitle;
    private boolean mVisible;

    public DJIMarkerOptions() {
        this.mVisible = true;
        this.gUN = new PointF(0.5f, 0.5f);
        this.mVisible = true;
        this.gUS = true;
        this.mTitle = "";
    }

    public DJIMarkerOptions Illllllllllllllllllll(float f, float f1) {
    }

    public DJIMarkerOptions Kkkk(DJILatLng dJILatLng0) {
    }

    public DJIMarkerOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptor dJIBitmapDescriptor0) {
        this.gUO = dJIBitmapDescriptor0;
        return this;
    }

    public DJIMarkerOptions aA(float f) {
    }

    public DJIBitmapDescriptor bSA() {
    }

    public boolean bSB() {
    }

    public boolean bSC() {
    }

    public DJILatLng bSs() {
    }

    public boolean bSz() {
        return this.gUL;
    }

    public float getAnchorU() {
    }

    public float getAnchorV() {
    }

    public float getRotation() {
    }

    public String getTitle() {
    }

    public int getZIndex() {
        return this.gUP;
    }

    public boolean isFlat() {
    }

    public boolean isInfoWindowEnable() {
    }

    public DJIMarkerOptions lK(boolean z) {
    }

    public DJIMarkerOptions lL(boolean z) {
    }

    public DJIMarkerOptions lM(boolean z) {
    }

    public DJIMarkerOptions lN(boolean z) {
    }

    public DJIMarkerOptions mV(String s) {
    }

    public DJIMarkerOptions yq(int v) {
        this.gUP = v;
        return this;
    }
}

