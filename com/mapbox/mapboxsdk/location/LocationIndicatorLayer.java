package com.mapbox.mapboxsdk.location;

import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.style.layers.TransitionOptions;
import com.mapbox.mapboxsdk.utils.ColorUtils;

class LocationIndicatorLayer extends Layer {
    LocationIndicatorLayer(long v) {
    }

    public LocationIndicatorLayer(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetAccuracyRadiusColorTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetShadowImageSizeTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    public LocationIndicatorLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_propertyValue);
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    public PropertyValue csA() {
    }

    public PropertyValue csB() {
    }

    public PropertyValue csC() {
    }

    public PropertyValue csD() {
    }

    public PropertyValue csE() {
    }

    public PropertyValue csF() {
        this.checkThread();
        return new PropertyValue("location", this.nativeGetLocation());
    }

    public TransitionOptions csG() {
    }

    public PropertyValue csH() {
    }

    public TransitionOptions csI() {
    }

    public PropertyValue csJ() {
    }

    public TransitionOptions csK() {
    }

    public PropertyValue csL() {
    }

    public TransitionOptions csM() {
    }

    public PropertyValue csN() {
    }

    public TransitionOptions csO() {
    }

    public PropertyValue csP() {
    }

    public int csQ() {
        this.checkThread();
        PropertyValue propertyValue0 = this.csP();
        if(propertyValue0.isValue()) {
            return ColorUtils.sp(((String)propertyValue0.getValue()));
        }
        throw new RuntimeException("accuracy-radius-color was set as a Function");
    }

    public TransitionOptions csR() {
    }

    public PropertyValue csS() {
    }

    public int csT() {
        this.checkThread();
        PropertyValue propertyValue0 = this.csS();
        if(propertyValue0.isValue()) {
            return ColorUtils.sp(((String)propertyValue0.getValue()));
        }
        throw new RuntimeException("accuracy-radius-border-color was set as a Function");
    }

    public TransitionOptions csU() {
    }

    public PropertyValue csz() {
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    public native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1) {
    }

    private native Object nativeGetAccuracyRadius() {
    }

    private native Object nativeGetAccuracyRadiusBorderColor() {
    }

    private native TransitionOptions nativeGetAccuracyRadiusBorderColorTransition() {
    }

    private native Object nativeGetAccuracyRadiusColor() {
    }

    private native TransitionOptions nativeGetAccuracyRadiusColorTransition() {
    }

    private native TransitionOptions nativeGetAccuracyRadiusTransition() {
    }

    private native Object nativeGetBearing() {
    }

    private native Object nativeGetBearingImage() {
    }

    private native Object nativeGetBearingImageSize() {
    }

    private native TransitionOptions nativeGetBearingImageSizeTransition() {
    }

    private native Object nativeGetImageTiltDisplacement() {
    }

    private native Object nativeGetLocation() {
    }

    private native TransitionOptions nativeGetLocationTransition() {
    }

    private native Object nativeGetPerspectiveCompensation() {
    }

    private native Object nativeGetShadowImage() {
    }

    private native Object nativeGetShadowImageSize() {
    }

    private native TransitionOptions nativeGetShadowImageSizeTransition() {
    }

    private native Object nativeGetTopImage() {
    }

    private native Object nativeGetTopImageSize() {
    }

    private native TransitionOptions nativeGetTopImageSizeTransition() {
    }

    private native void nativeSetAccuracyRadiusBorderColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetAccuracyRadiusColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetAccuracyRadiusTransition(long arg1, long arg2) {
    }

    private native void nativeSetBearingImageSizeTransition(long arg1, long arg2) {
    }

    private native void nativeSetLocationTransition(long arg1, long arg2) {
    }

    private native void nativeSetShadowImageSizeTransition(long arg1, long arg2) {
    }

    private native void nativeSetTopImageSizeTransition(long arg1, long arg2) {
    }
}

