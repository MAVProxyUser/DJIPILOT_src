package com.mapbox.mapboxsdk.style.layers;

import com.mapbox.mapboxsdk.utils.ColorUtils;

public class BackgroundLayer extends Layer {
    BackgroundLayer(long v) {
        super(v);
    }

    public BackgroundLayer(String s) {
        this.initialize(s);
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetBackgroundOpacityTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetBackgroundPatternTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    public BackgroundLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_propertyValue);
        return this;
    }

    public PropertyValue cxB() {
        this.checkThread();
        return new PropertyValue("background-color", this.nativeGetBackgroundColor());
    }

    public int cxC() {
        this.checkThread();
        PropertyValue propertyValue0 = this.cxB();
        if(propertyValue0.isValue()) {
            return ColorUtils.sp(((String)propertyValue0.getValue()));
        }
        throw new RuntimeException("background-color was set as a Function");
    }

    public TransitionOptions cxD() {
        this.checkThread();
        return this.nativeGetBackgroundColorTransition();
    }

    public PropertyValue cxE() {
    }

    public TransitionOptions cxF() {
        this.checkThread();
        return this.nativeGetBackgroundPatternTransition();
    }

    public PropertyValue cxG() {
    }

    public TransitionOptions cxH() {
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1) {
    }

    private native Object nativeGetBackgroundColor() {
    }

    private native TransitionOptions nativeGetBackgroundColorTransition() {
    }

    private native Object nativeGetBackgroundOpacity() {
    }

    private native TransitionOptions nativeGetBackgroundOpacityTransition() {
    }

    private native Object nativeGetBackgroundPattern() {
    }

    private native TransitionOptions nativeGetBackgroundPatternTransition() {
    }

    private native void nativeSetBackgroundColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetBackgroundOpacityTransition(long arg1, long arg2) {
    }

    private native void nativeSetBackgroundPatternTransition(long arg1, long arg2) {
    }
}

