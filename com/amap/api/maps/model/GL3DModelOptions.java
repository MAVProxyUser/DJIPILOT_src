package com.amap.api.maps.model;

import java.util.List;

public class GL3DModelOptions {
    private BitmapDescriptor bitmapDescriptor;
    private int fixedLength;
    private LatLng latLng;
    private float rotate;
    private List textrueList;
    private List vertextList;

    public GL3DModelOptions angle(float f) {
    }

    public float getAngle() {
        return this.rotate;
    }

    public BitmapDescriptor getBitmapDescriptor() {
    }

    public LatLng getLatLng() {
    }

    public int getModelFixedLength() {
        return this.fixedLength;
    }

    public List getTextrue() {
    }

    public List getVertext() {
        return this.vertextList;
    }

    public GL3DModelOptions position(LatLng latLng0) {
    }

    public GL3DModelOptions setModelFixedLength(int v) {
    }

    public GL3DModelOptions textureDrawable(BitmapDescriptor bitmapDescriptor0) {
        this.bitmapDescriptor = bitmapDescriptor0;
        return this;
    }

    public GL3DModelOptions vertexData(List list0, List list1) {
    }
}

