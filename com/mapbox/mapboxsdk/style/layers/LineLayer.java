package com.mapbox.mapboxsdk.style.layers;

import com.mapbox.mapboxsdk.style.expressions.Expression;

public class LineLayer extends Layer {
    LineLayer(long v) {
        super(v);
    }

    public LineLayer(String s, String s1) {
    }

    public LineLayer Illllllllllllllllllllllll(Expression expression0) {
    }

    public void Kkkkkkkkkkk(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetLinePatternTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Kkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
        this.checkThread();
        this.nativeSetLineBlurTransition(transitionOptions0.getDuration(), transitionOptions0.getDelay());
    }

    public void Kkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public void Kkkkkkkkkkkkkkkkkkk(TransitionOptions transitionOptions0) {
    }

    public LineLayer Wwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_propertyValue);
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    public Expression bWa() {
    }

    public int bWs() {
    }

    public String cxI() {
    }

    public String cxJ() {
    }

    public TransitionOptions czA() {
    }

    public PropertyValue czB() {
        this.checkThread();
        return new PropertyValue("line-gradient", this.nativeGetLineGradient());
    }

    public int czC() {
    }

    public PropertyValue czd() {
    }

    public PropertyValue cze() {
    }

    public PropertyValue czf() {
    }

    public PropertyValue czg() {
    }

    public PropertyValue czh() {
    }

    public PropertyValue czi() {
    }

    public TransitionOptions czj() {
        this.checkThread();
        return this.nativeGetLineOpacityTransition();
    }

    public PropertyValue czk() {
    }

    public TransitionOptions czl() {
    }

    public PropertyValue czm() {
    }

    public TransitionOptions czn() {
    }

    public PropertyValue czo() {
        this.checkThread();
        return new PropertyValue("line-translate-anchor", this.nativeGetLineTranslateAnchor());
    }

    public PropertyValue czp() {
    }

    public TransitionOptions czq() {
        this.checkThread();
        return this.nativeGetLineWidthTransition();
    }

    public PropertyValue czr() {
    }

    public TransitionOptions czs() {
    }

    public PropertyValue czt() {
    }

    public TransitionOptions czu() {
    }

    public PropertyValue czv() {
        this.checkThread();
        return new PropertyValue("line-blur", this.nativeGetLineBlur());
    }

    public TransitionOptions czw() {
    }

    public PropertyValue czx() {
    }

    public TransitionOptions czy() {
    }

    public PropertyValue czz() {
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, String arg2) {
    }

    private native Object nativeGetLineBlur() {
    }

    private native TransitionOptions nativeGetLineBlurTransition() {
    }

    private native Object nativeGetLineCap() {
    }

    private native Object nativeGetLineColor() {
    }

    private native TransitionOptions nativeGetLineColorTransition() {
    }

    private native Object nativeGetLineDasharray() {
    }

    private native TransitionOptions nativeGetLineDasharrayTransition() {
    }

    private native Object nativeGetLineGapWidth() {
    }

    private native TransitionOptions nativeGetLineGapWidthTransition() {
    }

    private native Object nativeGetLineGradient() {
    }

    private native Object nativeGetLineJoin() {
    }

    private native Object nativeGetLineMiterLimit() {
    }

    private native Object nativeGetLineOffset() {
    }

    private native TransitionOptions nativeGetLineOffsetTransition() {
    }

    private native Object nativeGetLineOpacity() {
    }

    private native TransitionOptions nativeGetLineOpacityTransition() {
    }

    private native Object nativeGetLinePattern() {
    }

    private native TransitionOptions nativeGetLinePatternTransition() {
    }

    private native Object nativeGetLineRoundLimit() {
    }

    private native Object nativeGetLineSortKey() {
    }

    private native Object nativeGetLineTranslate() {
    }

    private native Object nativeGetLineTranslateAnchor() {
    }

    private native TransitionOptions nativeGetLineTranslateTransition() {
    }

    private native Object nativeGetLineWidth() {
    }

    private native TransitionOptions nativeGetLineWidthTransition() {
    }

    private native void nativeSetLineBlurTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineColorTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineDasharrayTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineGapWidthTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineOffsetTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineOpacityTransition(long arg1, long arg2) {
    }

    private native void nativeSetLinePatternTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineTranslateTransition(long arg1, long arg2) {
    }

    private native void nativeSetLineWidthTransition(long arg1, long arg2) {
    }

    public void rg(String s) {
    }

    public LineLayer rm(String s) {
    }
}

