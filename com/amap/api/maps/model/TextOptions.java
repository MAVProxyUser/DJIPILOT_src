package com.amap.api.maps.model;

import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;

public final class TextOptions implements Parcelable {
    public static final TextOptionsCreator CREATOR;
    String a;
    private int alignX;
    private int alignY;
    private int backgroundColor;
    private int fontColor;
    private int fontSize;
    private boolean isVisible;
    private Object object;
    private LatLng position;
    private float rotate;
    private String text;
    private Typeface typeface;
    private float zIndex;

    static {
        TextOptions.CREATOR = new TextOptionsCreator();
    }

    public TextOptions align(int v, int v1) {
    }

    public TextOptions backgroundColor(int v) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TextOptions fontColor(int v) {
    }

    public TextOptions fontSize(int v) {
        this.fontSize = v;
        return this;
    }

    public int getAlignX() {
    }

    public int getAlignY() {
    }

    public int getBackgroundColor() {
    }

    public int getFontColor() {
        return this.fontColor;
    }

    public int getFontSize() {
    }

    public Object getObject() {
    }

    public LatLng getPosition() {
    }

    public float getRotate() {
        return this.rotate;
    }

    public String getText() {
    }

    public Typeface getTypeface() {
    }

    public float getZIndex() {
    }

    public boolean isVisible() {
    }

    public TextOptions position(LatLng latLng0) {
    }

    public TextOptions rotate(float f) {
    }

    public TextOptions setObject(Object object0) {
    }

    public TextOptions text(String s) {
    }

    public TextOptions typeface(Typeface typeface0) {
    }

    public TextOptions visible(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public TextOptions zIndex(float f) {
    }
}

