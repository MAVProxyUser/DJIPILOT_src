package com.mapbox.mapboxsdk.location;

import android.location.Location;
import android.util.SparseArray;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback;
import com.mapbox.mapboxsdk.maps.Projection;
import java.util.Set;

final class LocationAnimatorCoordinator {
    private static final String TAG;
    private final Projection gYL;
    int ibA;
    final SparseArray ibB;
    final SparseArray ibq;
    private Location ibr;
    private float ibs;
    private float ibt;
    private long ibu;
    private float ibv;
    private final MapboxAnimatorProvider ibw;
    private final MapboxAnimatorSetProvider ibx;
    private boolean iby;
    private boolean ibz;

    LocationAnimatorCoordinator(Projection projection0, MapboxAnimatorSetProvider mapboxAnimatorSetProvider0, MapboxAnimatorProvider mapboxAnimatorProvider0) {
    }

    private void AV(int v) {
    }

    void AW(int v) {
    }

    private void Illllllllllllllll(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, new Float[]{f, f1});
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0, boolean z) {
        MapboxFloatAnimator mapboxFloatAnimator0 = (MapboxFloatAnimator)this.ibq.get(4);
        if(mapboxFloatAnimator0 == null) {
            return;
        }
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, ((Float)mapboxFloatAnimator0.getTarget()).floatValue());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(4, ((float)cameraPosition0.bearing), Utils.Illlllllllllllll(f, ((float)cameraPosition0.bearing)));
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
        this.AV(9);
        AnimationsValueChangeListener mapboxAnimator$AnimationsValueChangeListener0 = (AnimationsValueChangeListener)this.ibB.get(9);
        if(mapboxAnimator$AnimationsValueChangeListener0 != null) {
            MapboxAnimatorProvider mapboxAnimatorProvider0 = this.ibw;
            int v = this.ibA;
            float f = locationComponentOptions0.cst();
            float f1 = locationComponentOptions0.csu();
            Interpolator interpolator0 = locationComponentOptions0.csw() == null ? new DecelerateInterpolator() : locationComponentOptions0.csw();
            PulsingLocationCircleAnimator pulsingLocationCircleAnimator0 = mapboxAnimatorProvider0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxAnimator$AnimationsValueChangeListener0, v, f, f1, interpolator0);
            this.ibq.put(9, pulsingLocationCircleAnimator0);
            this.cqJ();
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Set set0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng[] arr_latLng, Float[] arr_float) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, CameraPosition cameraPosition0, long v, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LatLng latLng0, LatLng latLng1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, new LatLng[]{latLng0, latLng1});
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LatLng[] arr_latLng) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Float[] arr_float) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Float[] arr_float, CancelableCallback mapboxMap$CancelableCallback0) {
        this.AV(v);
        AnimationsValueChangeListener mapboxAnimator$AnimationsValueChangeListener0 = (AnimationsValueChangeListener)this.ibB.get(v);
        if(mapboxAnimator$AnimationsValueChangeListener0 != null) {
            MapboxCameraAnimatorAdapter mapboxCameraAnimatorAdapter0 = this.ibw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_float, mapboxAnimator$AnimationsValueChangeListener0, mapboxMap$CancelableCallback0);
            this.ibq.put(v, mapboxCameraAnimatorAdapter0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int[] arr_v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng[] arr_latLng, Float[] arr_float) {
    }

    private LatLng[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, Location[] arr_location) {
    }

    private Float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Location[] arr_location) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, CameraPosition cameraPosition0, long v, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CameraPosition cameraPosition0) {
        if((this.ibt < 0.0f)) {
            this.ibt = f;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.cqH(), ((float)cameraPosition0.bearing));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((this.iby ? 500L : 0L), new int[]{3, 5});
        this.ibt = f;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, CameraPosition cameraPosition0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location[] arr_location, CameraPosition cameraPosition0, boolean z, boolean z1) {
    }

    void bd(float f) {
    }

    private LatLng cqF() {
    }

    private float cqG() {
    }

    private float cqH() {
    }

    private float cqI() {
    }

    private void cqJ() {
    }

    void cqK() {
        MapboxLatLngAnimator mapboxLatLngAnimator0 = (MapboxLatLngAnimator)this.ibq.get(0);
        MapboxFloatAnimator mapboxFloatAnimator0 = (MapboxFloatAnimator)this.ibq.get(2);
        MapboxFloatAnimator mapboxFloatAnimator1 = (MapboxFloatAnimator)this.ibq.get(3);
        MapboxFloatAnimator mapboxFloatAnimator2 = (MapboxFloatAnimator)this.ibq.get(6);
        if(mapboxLatLngAnimator0 != null && mapboxFloatAnimator0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, ((LatLng)mapboxLatLngAnimator0.getAnimatedValue()), ((LatLng)mapboxLatLngAnimator0.getTarget()));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, ((Float)mapboxFloatAnimator0.getAnimatedValue()).floatValue(), ((Float)mapboxFloatAnimator0.getTarget()).floatValue());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxLatLngAnimator0.getDuration() - mapboxLatLngAnimator0.getCurrentPlayTime(), new int[]{0, 2});
        }
        if(mapboxFloatAnimator1 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, this.cqH(), ((Float)mapboxFloatAnimator1.getTarget()).floatValue());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((this.iby ? 500L : 0L), new int[]{3});
        }
        if(mapboxFloatAnimator2 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibs, false);
        }
    }

    void cqL() {
    }

    void cqM() {
    }

    void cqN() {
    }

    void cqO() {
    }

    void cqP() {
    }

    void ni(boolean z) {
    }

    void nj(boolean z) {
    }
}

