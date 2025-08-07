package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.mapbox.mapboxsdk.camera.CameraPosition;

public class MapboxMapOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean iiH;
    private static final int iiL;
    private static final float iiM;
    private static final float iiN;
    private static final int iiO;
    private CameraPosition iiP;
    private boolean iiQ;
    private boolean iiR;
    private int iiS;
    private int[] iiT;
    private Drawable iiU;
    private boolean iiV;
    private int iiW;
    private int[] iiX;
    private int iiY;
    private boolean iiZ;
    private int ija;
    private int[] ijb;
    private double ijc;
    private double ijd;
    private boolean ije;
    private boolean ijf;
    private boolean ijg;
    private boolean ijh;
    private boolean iji;
    private boolean ijj;
    private boolean ijk;
    private boolean ijl;
    private int ijm;
    private boolean ijn;
    private boolean ijo;
    private String ijp;
    private String[] ijq;
    private String ijr;
    private boolean ijs;
    private boolean ijt;
    private int iju;
    private boolean ijv;
    private double maxZoom;
    private double minZoom;
    private float pixelRatio;

    static {
    }

    public MapboxMapOptions() {
    }

    private MapboxMapOptions(Parcel parcel0) {
    }

    MapboxMapOptions(Parcel parcel0, com.mapbox.mapboxsdk.maps.MapboxMapOptions.1 mapboxMapOptions$10) {
    }

    public MapboxMapOptions BA(int v) {
    }

    public MapboxMapOptions BB(int v) {
    }

    public MapboxMapOptions BC(int v) {
    }

    public MapboxMapOptions BD(int v) {
        this.iju = v;
        return this;
    }

    public MapboxMapOptions BE(int v) {
        this.ijm = v;
        return this;
    }

    public MapboxMapOptions Bz(int v) {
        this.iiS = v;
        return this;
    }

    public MapboxMapOptions Illlllllllllllllllll(double f) {
    }

    public MapboxMapOptions Illllllllllllllllllll(double f) {
    }

    public MapboxMapOptions Illlllllllllllllllllll(double f) {
    }

    public MapboxMapOptions Illllllllllllllllllllll(double f) {
        this.minZoom = f;
        return this;
    }

    public MapboxMapOptions Illllllllllllllllllllllllllll(Drawable drawable0) {
    }

    public MapboxMapOptions Kkkkkkkkkkkkkkkkkkkkkkkkkk(int[] arr_v) {
    }

    public MapboxMapOptions Www(int[] arr_v) {
        this.iiX = arr_v;
        return this;
    }

    public MapboxMapOptions Wwww(int[] arr_v) {
    }

    public MapboxMapOptions Wwwwwww(String[] arr_s) {
    }

    public static MapboxMapOptions Wwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    public MapboxMapOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
    }

    static MapboxMapOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0, Context context0, TypedArray typedArray0) {
    }

    public static MapboxMapOptions bN(Context context0) {
    }

    public MapboxMapOptions bw(float f) {
    }

    public boolean cuH() {
        return this.ijv;
    }

    public boolean cuI() {
    }

    public String cuJ() {
    }

    public String cuK() {
    }

    public CameraPosition cuL() {
    }

    public double cuM() {
    }

    public double cuN() {
    }

    public double cuO() {
    }

    public double cuP() {
    }

    public int cuQ() {
    }

    public int[] cuR() {
    }

    public boolean cuS() {
    }

    public boolean cuT() {
    }

    public int cuU() {
    }

    public int[] cuV() {
        return this.iiX;
    }

    public boolean cuW() {
    }

    public boolean cuX() {
        return this.ijj;
    }

    public boolean cuY() {
    }

    public boolean cuZ() {
    }

    public boolean cuq() {
    }

    public int cur() {
    }

    public int cva() {
    }

    public int[] cvb() {
        return this.ijb;
    }

    public int cvc() {
    }

    public boolean cvd() {
    }

    public boolean cve() {
    }

    public boolean cvf() {
    }

    public int cvg() {
    }

    public String cvh() {
    }

    public boolean cvi() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public boolean getCompassEnabled() {
        return this.iiQ;
    }

    public Drawable getCompassImage() {
        return this.iiU;
    }

    public float getPixelRatio() {
    }

    public boolean getRotateGesturesEnabled() {
        return this.ije;
    }

    public boolean getScrollGesturesEnabled() {
    }

    public boolean getTiltGesturesEnabled() {
    }

    public boolean getZoomGesturesEnabled() {
    }

    @Override
    public int hashCode() {
    }

    public MapboxMapOptions nC(boolean z) {
        this.iiH = z;
        return this;
    }

    public MapboxMapOptions nD(boolean z) {
    }

    public MapboxMapOptions nE(boolean z) {
    }

    public MapboxMapOptions nF(boolean z) {
        this.iiV = z;
        return this;
    }

    public MapboxMapOptions nG(boolean z) {
        this.iiZ = z;
        return this;
    }

    public MapboxMapOptions nH(boolean z) {
        this.ije = z;
        return this;
    }

    public MapboxMapOptions nI(boolean z) {
    }

    public MapboxMapOptions nJ(boolean z) {
        this.ijg = z;
        return this;
    }

    public MapboxMapOptions nK(boolean z) {
    }

    public MapboxMapOptions nL(boolean z) {
    }

    public MapboxMapOptions nM(boolean z) {
    }

    public MapboxMapOptions nN(boolean z) {
        this.ijk = z;
        return this;
    }

    public MapboxMapOptions nO(boolean z) {
    }

    public MapboxMapOptions nP(boolean z) {
    }

    @Deprecated
    public MapboxMapOptions nQ(boolean z) {
        this.ijl = z;
        return this;
    }

    public MapboxMapOptions nR(boolean z) {
        this.ijv = z;
        return this;
    }

    public MapboxMapOptions nS(boolean z) {
    }

    public void nT(boolean z) {
        this.ijn = z;
    }

    public MapboxMapOptions qo(String s) {
    }

    public MapboxMapOptions qp(String s) {
    }

    public MapboxMapOptions qq(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.maps.MapboxMapOptions.1 implements Parcelable.Creator {
        public MapboxMapOptions[] BF(int v) {
        }

        public MapboxMapOptions Illllllllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

