package com.dji.mapkit.map.mapbox.annotation.options;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.dji.mapkit.core.models.DJILatLng;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MarkerDescriptor {
    private Bitmap bitmap;
    private DJILatLng fCf;
    private PointF gZf;
    private boolean gZg;
    private String iconId;
    private float rotation;
    private String title;
    private boolean visible;

    public MarkerDescriptor(DJILatLng dJILatLng0, String s, Bitmap bitmap0, PointF pointF0, float f, boolean z, boolean z1, String s1) {
    }

    public MarkerDescriptor(DJILatLng dJILatLng0, String s, Bitmap bitmap0, PointF pointF0, float f, boolean z, boolean z1, String s1, int v, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public final void Kkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public static MarkerDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerDescriptor markerDescriptor0, DJILatLng dJILatLng0, String s, Bitmap bitmap0, PointF pointF0, float f, boolean z, boolean z1, String s1, int v, Object object0) {
    }

    public final MarkerDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, String s, Bitmap bitmap0, PointF pointF0, float f, boolean z, boolean z1, String s1) {
    }

    public final boolean bSC() {
    }

    public final DJILatLng bSs() {
        return this.fCf;
    }

    public final boolean bSz() {
    }

    public final String bUV() {
    }

    public final PointF bUX() {
        return this.gZf;
    }

    public final DJILatLng bUY() {
    }

    public final Bitmap bUZ() {
    }

    public final PointF bVa() {
        return this.gZf;
    }

    public final float bVb() {
    }

    public final boolean bVc() {
    }

    public final boolean bVd() {
    }

    public final String bVe() {
    }

    public final String component2() {
        return this.iconId;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final Bitmap getBitmap() {
    }

    public final float getRotation() {
    }

    public final String getTitle() {
    }

    @Override
    public int hashCode() {
    }

    public final void nl(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "<set-?>");
        this.iconId = s;
    }

    public final void setBitmap(Bitmap bitmap0) {
        this.bitmap = bitmap0;
    }

    public final void setDraggable(boolean z) {
        this.gZg = z;
    }

    public final void setRotation(float f) {
    }

    public final void setTitle(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "<set-?>");
        this.title = s;
    }

    public final void setVisible(boolean z) {
    }

    @Override
    public String toString() {
    }
}

