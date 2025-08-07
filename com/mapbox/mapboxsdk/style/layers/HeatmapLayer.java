package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonElement;
import com.mapbox.mapboxsdk.style.expressions.Expression.Converter;
import com.mapbox.mapboxsdk.style.expressions.Expression;

public class HeatmapLayer extends Layer {
    HeatmapLayer(long v) {
    }

    public HeatmapLayer(String s, String s1) {
    }

    public HeatmapLayer Illlllllllllllllllllllllll(Expression expression0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expression0);
        return this;
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetHeatmapIntensityTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public HeatmapLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    public Expression bWa() {
        this.checkThread();
        JsonElement jsonElement0 = this.nativeGetFilter();
        return jsonElement0 == null ? null : Converter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonElement0);
    }

    public String cxI() {
    }

    public String cxJ() {
    }

    public PropertyValue cyG() {
    }

    public TransitionOptions cyH() {
        this.checkThread();
        return this.nativeGetHeatmapRadiusTransition();
    }

    public PropertyValue cyI() {
    }

    public PropertyValue cyJ() {
    }

    public TransitionOptions cyK() {
        this.checkThread();
        return this.nativeGetHeatmapIntensityTransition();
    }

    public PropertyValue cyL() {
    }

    public int cyM() {
    }

    public PropertyValue cyN() {
        this.checkThread();
        return new PropertyValue("heatmap-opacity", this.nativeGetHeatmapOpacity());
    }

    public TransitionOptions cyO() {
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, String arg2) {
    }

    private native Object nativeGetHeatmapColor() {
    }

    private native Object nativeGetHeatmapIntensity() {
    }

    private native TransitionOptions nativeGetHeatmapIntensityTransition() {
    }

    private native Object nativeGetHeatmapOpacity() {
    }

    private native TransitionOptions nativeGetHeatmapOpacityTransition() {
    }

    private native Object nativeGetHeatmapRadius() {
    }

    private native TransitionOptions nativeGetHeatmapRadiusTransition() {
    }

    private native Object nativeGetHeatmapWeight() {
    }

    private native void nativeSetHeatmapIntensityTransition(long arg1, long arg2) {
    }

    private native void nativeSetHeatmapOpacityTransition(long arg1, long arg2) {
    }

    private native void nativeSetHeatmapRadiusTransition(long arg1, long arg2) {
    }

    public void rg(String s) {
        this.checkThread();
        this.nativeSetSourceLayer(s);
    }

    public HeatmapLayer rk(String s) {
    }
}

