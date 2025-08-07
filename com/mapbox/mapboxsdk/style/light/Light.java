package com.mapbox.mapboxsdk.style.light;

import com.mapbox.mapboxsdk.style.layers.TransitionOptions;
import com.mapbox.mapboxsdk.utils.ColorUtils;

public class Light {
    private static final String TAG;
    private long nativePtr;

    Light(long v) {
    }

    public void Illlllllllllllllll(TransitionOptions transitionOptions0) {
    }

    public void Illllllllllllllllll(TransitionOptions transitionOptions0) {
    }

    public void Illlllllllllllllllll(TransitionOptions transitionOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Position position0) {
    }

    public void bB(float f) {
        this.checkThread();
        this.nativeSetIntensity(f);
    }

    public String cBk() {
    }

    public Position cBl() {
    }

    public TransitionOptions cBm() {
    }

    public String cBn() {
        this.checkThread();
        return this.nativeGetColor();
    }

    public TransitionOptions cBo() {
    }

    public float cBp() {
        this.checkThread();
        return this.nativeGetIntensity();
    }

    public TransitionOptions cBq() {
    }

    private void checkThread() {
    }

    private native String nativeGetAnchor() {
    }

    private native String nativeGetColor() {
    }

    private native TransitionOptions nativeGetColorTransition() {
    }

    private native float nativeGetIntensity() {
    }

    private native TransitionOptions nativeGetIntensityTransition() {
    }

    private native Position nativeGetPosition() {
    }

    private native TransitionOptions nativeGetPositionTransition() {
    }

    private native void nativeSetAnchor(String arg1) {
    }

    private native void nativeSetColor(String arg1) {
    }

    private native void nativeSetColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetIntensity(float arg1) {
    }

    private native void nativeSetIntensityTransition(long arg1, long arg2) {
    }

    private native void nativeSetPosition(Position arg1) {
    }

    private native void nativeSetPositionTransition(long arg1, long arg2) {
    }

    public void setColor(int v) {
        this.checkThread();
        this.nativeSetColor(ColorUtils.Cm(v));
    }

    public void si(String s) {
    }

    public void sj(String s) {
    }
}

