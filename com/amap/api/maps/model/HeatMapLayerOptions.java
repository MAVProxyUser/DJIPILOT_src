package com.amap.api.maps.model;

import java.util.Collection;

public class HeatMapLayerOptions {
    public static final Gradient DEFAULT_GRADIENT;
    private static final int[] DEFAULT_GRADIENT_COLORS;
    private static final float[] DEFAULT_GRADIENT_START_POINTS;
    public static final double DEFAULT_OPACITY;
    public static final int DEFAULT_RADIUS;
    public static final int TYPE_GRID;
    public static final int TYPE_HEXAGON;
    public static final int TYPE_NORMAL;
    private boolean isVisible;
    private Collection mData;
    private float mGap;
    private Gradient mGradient;
    private float mOpacity;
    private float mSize;
    private int mType;
    private double maxIntensity;
    private float maxZoom;
    private float minZoom;
    private float zIndex;

    static {
    }

    private static Collection a(Collection collection0) {
    }

    public HeatMapLayerOptions data(Collection collection0) {
    }

    public HeatMapLayerOptions gap(float f) {
    }

    public Collection getData() {
        return this.mData;
    }

    public float getGap() {
    }

    public Gradient getGradient() {
    }

    public double getMaxIntensity() {
    }

    public float getMaxZoom() {
    }

    public float getMinZoom() {
    }

    public float getOpacity() {
        return this.mOpacity;
    }

    public float getSize() {
    }

    public int getType() {
    }

    public float getZIndex() {
    }

    public HeatMapLayerOptions gradient(Gradient gradient0) {
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public HeatMapLayerOptions maxIntensity(double f) {
    }

    public HeatMapLayerOptions maxZoom(float f) {
    }

    public HeatMapLayerOptions minZoom(float f) {
    }

    public HeatMapLayerOptions opacity(float f) {
    }

    public HeatMapLayerOptions size(float f) {
        this.mSize = f;
        return this;
    }

    public HeatMapLayerOptions type(int v) {
    }

    public HeatMapLayerOptions visible(boolean z) {
    }

    public HeatMapLayerOptions weightedData(Collection collection0) {
    }

    public HeatMapLayerOptions zIndex(float f) {
    }
}

