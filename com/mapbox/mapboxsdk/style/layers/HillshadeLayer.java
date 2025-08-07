package com.mapbox.mapboxsdk.style.layers;

import com.mapbox.mapboxsdk.utils.ColorUtils;

public class HillshadeLayer extends Layer {
    HillshadeLayer(long v) {
    }

    public HillshadeLayer(String s, String s1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public HillshadeLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_propertyValue);
        return this;
    }

    public String cxI() {
    }

    public PropertyValue cyP() {
    }

    public PropertyValue cyQ() {
        this.checkThread();
        return new PropertyValue("hillshade-illumination-anchor", this.nativeGetHillshadeIlluminationAnchor());
    }

    public PropertyValue cyR() {
    }

    public TransitionOptions cyS() {
        this.checkThread();
        return this.nativeGetHillshadeExaggerationTransition();
    }

    public PropertyValue cyT() {
    }

    public int cyU() {
        this.checkThread();
        PropertyValue propertyValue0 = this.cyT();
        if(propertyValue0.isValue()) {
            return ColorUtils.sp(((String)propertyValue0.getValue()));
        }
        throw new RuntimeException("hillshade-shadow-color was set as a Function");
    }

    public TransitionOptions cyV() {
        this.checkThread();
        return this.nativeGetHillshadeShadowColorTransition();
    }

    public PropertyValue cyW() {
        this.checkThread();
        return new PropertyValue("hillshade-highlight-color", this.nativeGetHillshadeHighlightColor());
    }

    public int cyX() {
    }

    public TransitionOptions cyY() {
    }

    public PropertyValue cyZ() {
        this.checkThread();
        return new PropertyValue("hillshade-accent-color", this.nativeGetHillshadeAccentColor());
    }

    public int cza() {
    }

    public TransitionOptions czb() {
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, String arg2) {
    }

    private native Object nativeGetHillshadeAccentColor() {
    }

    private native TransitionOptions nativeGetHillshadeAccentColorTransition() {
    }

    private native Object nativeGetHillshadeExaggeration() {
    }

    private native TransitionOptions nativeGetHillshadeExaggerationTransition() {
    }

    private native Object nativeGetHillshadeHighlightColor() {
    }

    private native TransitionOptions nativeGetHillshadeHighlightColorTransition() {
    }

    private native Object nativeGetHillshadeIlluminationAnchor() {
    }

    private native Object nativeGetHillshadeIlluminationDirection() {
    }

    private native Object nativeGetHillshadeShadowColor() {
    }

    private native TransitionOptions nativeGetHillshadeShadowColorTransition() {
    }

    private native void nativeSetHillshadeAccentColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetHillshadeExaggerationTransition(long arg1, long arg2) {
    }

    private native void nativeSetHillshadeHighlightColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetHillshadeShadowColorTransition(long arg1, long arg2) {
    }

    public void rg(String s) {
    }

    public HillshadeLayer rl(String s) {
    }
}

