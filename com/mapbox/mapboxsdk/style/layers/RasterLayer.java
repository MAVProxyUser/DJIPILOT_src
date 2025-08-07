package com.mapbox.mapboxsdk.style.layers;

public class RasterLayer extends Layer {
    RasterLayer(long v) {
    }

    public RasterLayer(String s, String s1) {
    }

    public void Kkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkk(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetRasterOpacityTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public RasterLayer Wwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
    }

    public String cxI() {
    }

    public PropertyValue czG() {
    }

    public TransitionOptions czH() {
    }

    public PropertyValue czI() {
    }

    public TransitionOptions czJ() {
    }

    public PropertyValue czK() {
    }

    public TransitionOptions czL() {
    }

    public PropertyValue czM() {
        this.checkThread();
        return new PropertyValue("raster-brightness-max", this.nativeGetRasterBrightnessMax());
    }

    public TransitionOptions czN() {
    }

    public PropertyValue czO() {
    }

    public TransitionOptions czP() {
    }

    public PropertyValue czQ() {
    }

    public TransitionOptions czR() {
    }

    public PropertyValue czS() {
        this.checkThread();
        return new PropertyValue("raster-resampling", this.nativeGetRasterResampling());
    }

    public PropertyValue czT() {
        this.checkThread();
        return new PropertyValue("raster-fade-duration", this.nativeGetRasterFadeDuration());
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, String arg2) {
    }

    private native Object nativeGetRasterBrightnessMax() {
    }

    private native TransitionOptions nativeGetRasterBrightnessMaxTransition() {
    }

    private native Object nativeGetRasterBrightnessMin() {
    }

    private native TransitionOptions nativeGetRasterBrightnessMinTransition() {
    }

    private native Object nativeGetRasterContrast() {
    }

    private native TransitionOptions nativeGetRasterContrastTransition() {
    }

    private native Object nativeGetRasterFadeDuration() {
    }

    private native Object nativeGetRasterHueRotate() {
    }

    private native TransitionOptions nativeGetRasterHueRotateTransition() {
    }

    private native Object nativeGetRasterOpacity() {
    }

    private native TransitionOptions nativeGetRasterOpacityTransition() {
    }

    private native Object nativeGetRasterResampling() {
    }

    private native Object nativeGetRasterSaturation() {
    }

    private native TransitionOptions nativeGetRasterSaturationTransition() {
    }

    private native void nativeSetRasterBrightnessMaxTransition(long arg1, long arg2) {
    }

    private native void nativeSetRasterBrightnessMinTransition(long arg1, long arg2) {
    }

    private native void nativeSetRasterContrastTransition(long arg1, long arg2) {
    }

    private native void nativeSetRasterHueRotateTransition(long arg1, long arg2) {
    }

    private native void nativeSetRasterOpacityTransition(long arg1, long arg2) {
    }

    private native void nativeSetRasterSaturationTransition(long arg1, long arg2) {
    }

    public void rg(String s) {
    }

    public RasterLayer sg(String s) {
    }
}

