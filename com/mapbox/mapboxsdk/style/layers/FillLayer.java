package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonElement;
import com.mapbox.mapboxsdk.style.expressions.Expression.Converter;
import com.mapbox.mapboxsdk.style.expressions.Expression;

public class FillLayer extends Layer {
    FillLayer(long v) {
    }

    public FillLayer(String s, String s1) {
    }

    public FillLayer Illllllllllllllllllllllllll(Expression expression0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expression0);
        return this;
    }

    public void Www(TransitionOptions transitionOptions0) {
    }

    public void Wwww(TransitionOptions transitionOptions0) {
    }

    public void Wwwww(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetFillOutlineColorTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Wwwwww(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetFillColorTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Wwwwwww(TransitionOptions transitionOptions0) {
    }

    public FillLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    public Expression bWa() {
        this.checkThread();
        JsonElement jsonElement0 = this.nativeGetFilter();
        return jsonElement0 == null ? null : Converter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonElement0);
    }

    public int bWg() {
    }

    public int bWi() {
    }

    public String cxI() {
        this.checkThread();
        return this.nativeGetSourceId();
    }

    public String cxJ() {
    }

    public TransitionOptions cyA() {
    }

    public PropertyValue cyB() {
    }

    public TransitionOptions cyC() {
    }

    public PropertyValue cyD() {
        this.checkThread();
        return new PropertyValue("fill-translate-anchor", this.nativeGetFillTranslateAnchor());
    }

    public PropertyValue cyE() {
    }

    public TransitionOptions cyF() {
    }

    public PropertyValue cyt() {
        this.checkThread();
        return new PropertyValue("fill-sort-key", this.nativeGetFillSortKey());
    }

    public PropertyValue cyu() {
    }

    public PropertyValue cyv() {
    }

    public TransitionOptions cyw() {
    }

    public PropertyValue cyx() {
    }

    public TransitionOptions cyy() {
    }

    public PropertyValue cyz() {
        this.checkThread();
        return new PropertyValue("fill-outline-color", this.nativeGetFillOutlineColor());
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, String arg2) {
    }

    private native Object nativeGetFillAntialias() {
    }

    private native Object nativeGetFillColor() {
    }

    private native TransitionOptions nativeGetFillColorTransition() {
    }

    private native Object nativeGetFillOpacity() {
    }

    private native TransitionOptions nativeGetFillOpacityTransition() {
    }

    private native Object nativeGetFillOutlineColor() {
    }

    private native TransitionOptions nativeGetFillOutlineColorTransition() {
    }

    private native Object nativeGetFillPattern() {
    }

    private native TransitionOptions nativeGetFillPatternTransition() {
    }

    private native Object nativeGetFillSortKey() {
    }

    private native Object nativeGetFillTranslate() {
    }

    private native Object nativeGetFillTranslateAnchor() {
    }

    private native TransitionOptions nativeGetFillTranslateTransition() {
    }

    private native void nativeSetFillColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetFillOpacityTransition(long arg1, long arg2) {
    }

    private native void nativeSetFillOutlineColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetFillPatternTransition(long arg1, long arg2) {
    }

    private native void nativeSetFillTranslateTransition(long arg1, long arg2) {
    }

    public void rg(String s) {
    }

    public FillLayer rj(String s) {
    }
}

