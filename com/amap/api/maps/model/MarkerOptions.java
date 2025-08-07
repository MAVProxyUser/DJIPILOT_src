package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class MarkerOptions implements Parcelable {
    public static final MarkerOptionsCreator CREATOR;
    String a;
    private float anchorU;
    private float anchorV;
    private float angleOffset;
    float b;
    private ArrayList bitmapDescriptors;
    boolean c;
    boolean d;
    int e;
    float f;
    private boolean isBelowMaskLayer;
    private boolean isDraggable;
    private boolean isFlat;
    private boolean isGps;
    private boolean isRotatingMode;
    private boolean isVisible;
    private LatLng latLng;
    private int offsetX;
    private int offsetY;
    private int period;
    private boolean perspective;
    private String snippet;
    private String title;
    private float zIndex;

    static {
    }

    private void a() {
        if(this.bitmapDescriptors == null) {
            try {
                this.bitmapDescriptors = new ArrayList();
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
            return;
        }
    }

    public MarkerOptions alpha(float f) {
    }

    public MarkerOptions anchor(float f, float f1) {
    }

    protected MarkerOptions angleOffset(float f) {
        this.angleOffset = f;
        return this;
    }

    public MarkerOptions autoOverturnInfoWindow(boolean z) {
    }

    public MarkerOptions belowMaskLayer(boolean z) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public MarkerOptions displayLevel(int v) {
    }

    public MarkerOptions draggable(boolean z) {
    }

    public float getAlpha() {
    }

    public float getAnchorU() {
    }

    public float getAnchorV() {
    }

    public float getAngleOffset() {
        return this.angleOffset;
    }

    public int getDisplayLevel() {
    }

    public BitmapDescriptor getIcon() {
    }

    public ArrayList getIcons() {
        return this.bitmapDescriptors;
    }

    public int getInfoWindowOffsetX() {
    }

    public int getInfoWindowOffsetY() {
    }

    public int getPeriod() {
    }

    public LatLng getPosition() {
    }

    public float getRotateAngle() {
    }

    public String getSnippet() {
        return this.snippet;
    }

    public String getTitle() {
    }

    public float getZIndex() {
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor0) {
    }

    public MarkerOptions icons(ArrayList arrayList0) {
    }

    public MarkerOptions infoWindowEnable(boolean z) {
    }

    public boolean isBelowMaskLayer() {
        return this.isBelowMaskLayer;
    }

    public boolean isDraggable() {
        return this.isDraggable;
    }

    public boolean isFlat() {
    }

    public boolean isGps() {
    }

    public boolean isInfoWindowAutoOverturn() {
    }

    public boolean isInfoWindowEnable() {
        return this.d;
    }

    public boolean isPerspective() {
    }

    public boolean isRotatingMode() {
    }

    public boolean isVisible() {
    }

    public MarkerOptions period(int v) {
    }

    public MarkerOptions perspective(boolean z) {
    }

    public MarkerOptions position(LatLng latLng0) {
    }

    public MarkerOptions rotateAngle(float f) {
    }

    public MarkerOptions rotatingIcons(ArrayList arrayList0, float f) {
    }

    public MarkerOptions setFlat(boolean z) {
        this.isFlat = z;
        return this;
    }

    public MarkerOptions setGps(boolean z) {
        this.isGps = z;
        return this;
    }

    public MarkerOptions setInfoWindowOffset(int v, int v1) {
    }

    protected MarkerOptions setRotatingMode(boolean z) {
        this.isRotatingMode = z;
        return this;
    }

    public MarkerOptions snippet(String s) {
    }

    public MarkerOptions title(String s) {
    }

    public MarkerOptions visible(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.latLng, v);
        parcel0.writeString(this.title);
        parcel0.writeString(this.snippet);
        parcel0.writeFloat(this.anchorU);
        parcel0.writeFloat(this.anchorV);
        parcel0.writeInt(this.offsetX);
        parcel0.writeInt(this.offsetY);
        parcel0.writeBooleanArray(new boolean[]{this.isVisible, this.isDraggable, this.isGps, this.isFlat, this.c, this.d, this.isBelowMaskLayer, this.isRotatingMode});
        parcel0.writeString(this.a);
        parcel0.writeInt(this.period);
        parcel0.writeList(this.bitmapDescriptors);
        parcel0.writeFloat(this.zIndex);
        parcel0.writeFloat(this.b);
        parcel0.writeInt(this.e);
        parcel0.writeFloat(this.f);
        parcel0.writeFloat(this.angleOffset);
        if(this.bitmapDescriptors != null && this.bitmapDescriptors.size() != 0) {
            parcel0.writeParcelable(((Parcelable)this.bitmapDescriptors.get(0)), v);
        }
    }

    public MarkerOptions zIndex(float f) {
        this.zIndex = f;
        return this;
    }
}

