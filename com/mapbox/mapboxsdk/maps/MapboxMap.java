package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.android.gestures.RotateGestureDetector;
import com.mapbox.android.gestures.ShoveGestureDetector;
import com.mapbox.android.gestures.StandardScaleGestureDetector;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.annotations.Annotation;
import com.mapbox.mapboxsdk.annotations.BaseMarkerOptions;
import com.mapbox.mapboxsdk.annotations.Marker;
import com.mapbox.mapboxsdk.annotations.MarkerOptions;
import com.mapbox.mapboxsdk.annotations.Polygon;
import com.mapbox.mapboxsdk.annotations.PolygonOptions;
import com.mapbox.mapboxsdk.annotations.Polyline;
import com.mapbox.mapboxsdk.annotations.PolylineOptions;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.camera.CameraUpdate;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.location.LocationComponent;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.offline.OfflineRegionDefinition;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.util.List;

public final class MapboxMap {
    public interface CancelableCallback {
        void onCancel();

        void onFinish();
    }

    public interface InfoWindowAdapter {
        View Wwwwwwwwwwwwwwwwwwwwwwww(Marker arg1);
    }

    public interface OnCameraIdleListener {
        void crt();
    }

    public interface OnCameraMoveCanceledListener {
        void ctx();
    }

    public interface OnCameraMoveListener {
        void bVy();
    }

    public interface OnCameraMoveStartedListener {
        public static final int iiI;
        public static final int iiJ;
        public static final int iiK;

        void yW(int arg1);
    }

    public interface OnCompassAnimationListener {
        void cue();

        void cuf();
    }

    public interface OnDeveloperAnimationListener {
        void crs();
    }

    public interface OnFlingListener {
        void onFling();
    }

    public interface OnFpsChangedListener {
        void Illlllllllllllllllllllll(double arg1);
    }

    interface OnGesturesManagerInteractionListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidGesturesManager arg1, boolean arg2, boolean arg3);

        AndroidGesturesManager ctV();

        void cuh();
    }

    public interface OnInfoWindowClickListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwww(Marker arg1);
    }

    public interface OnInfoWindowCloseListener {
        void Wwwwwwwwwwwwwwwwwwwwww(Marker arg1);
    }

    public interface OnInfoWindowLongClickListener {
        void Wwwwwwwwwwwwwwwwwwwww(Marker arg1);
    }

    public interface OnMapClickListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng arg1);
    }

    public interface OnMapLongClickListener {
        boolean Wwwwwwwwwwwwww(LatLng arg1);
    }

    public interface OnMarkerClickListener {
        boolean Wwwwwwwwwwwwwwwwwwww(Marker arg1);
    }

    public interface OnMoveListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);
    }

    public interface OnPolygonClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon arg1);
    }

    public interface OnPolylineClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline arg1);
    }

    public interface OnRotateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);
    }

    public interface OnScaleListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector arg1);
    }

    public interface OnShoveListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap arg1);
    }

    private static final String TAG;
    private final Projection gYL;
    private Style gYR;
    private final Transform ibD;
    private final UiSettings ihw;
    private AnnotationManager ihx;
    private final CameraChangeDispatcher ihy;
    private final OnGesturesManagerInteractionListener iiC;
    private final List iiD;
    private final List iiE;
    private OnStyleLoaded iiF;
    private LocationComponent iiG;
    private boolean iiH;
    private final NativeMap iil;
    private OnFpsChangedListener onFpsChangedListener;
    private boolean started;

    MapboxMap(NativeMap nativeMap0, Transform transform0, UiSettings uiSettings0, Projection projection0, OnGesturesManagerInteractionListener mapboxMap$OnGesturesManagerInteractionListener0, CameraChangeDispatcher cameraChangeDispatcher0, List list0) {
    }

    public void By(int v) {
    }

    public void Illllllllllllll(float f, float f1) {
    }

    public void Illllllllllllllllllllllll(double f) {
    }

    public void Illlllllllllllllllllllllll(double f) {
    }

    public void Illllllllllllllllllllllllll(double f) {
    }

    public void Illlllllllllllllllllllllllll(double f) {
    }

    void Wwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
        this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(marker0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener mapboxMap$OnShoveListener0) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener mapboxMap$OnShoveListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
        this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(annotation0);
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
        this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(marker0);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, long v) {
        this.cuG();
        this.iil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((double)f), ((double)f1), v);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MapboxMapOptions mapboxMapOptions0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
        if(marker0 == null) {
            Logger.w("Mbgl-MapboxMap", "marker was null, so just returning");
            return;
        }
        this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(marker0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline polyline0) {
        this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polyline0);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, int v) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, int v, CancelableCallback mapboxMap$CancelableCallback0) {
        if(v > 0) {
            this.cuG();
            this.ibD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, cameraUpdate0, v, mapboxMap$CancelableCallback0);
            return;
        }
        throw new IllegalArgumentException("Null duration passed into animateCamera");
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, CancelableCallback mapboxMap$CancelableCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraUpdate0, 300, mapboxMap$CancelableCallback0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraIdleListener mapboxMap$OnCameraIdleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveCanceledListener mapboxMap$OnCameraMoveCanceledListener0) {
        this.ihy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnCameraMoveCanceledListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveListener mapboxMap$OnCameraMoveListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveStartedListener mapboxMap$OnCameraMoveStartedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener mapboxMap$OnFlingListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener mapboxMap$OnMapClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener mapboxMap$OnMapLongClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener mapboxMap$OnMoveListener0) {
        this.iiC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnMoveListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener mapboxMap$OnRotateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener mapboxMap$OnScaleListener0) {
    }

    @Deprecated
    public Marker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMarkerOptions baseMarkerOptions0) {
        return this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseMarkerOptions0, this);
    }

    public Marker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerOptions markerOptions0) {
    }

    public Polygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonOptions polygonOptions0) {
    }

    public Polyline Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolylineOptions polylineOptions0) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f, double f1) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, int[] arr_v) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, int[] arr_v, double f, double f1) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, double f, double f1) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(latLngBounds0, new int[]{0, 0, 0, 0}, f, f1);
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, int[] arr_v) {
    }

    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, int[] arr_v, double f, double f1) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, Expression expression0, String[] arr_s) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, String[] arr_s) {
        return this.iil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF0, arr_s, null);
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Expression expression0, String[] arr_s) {
        return this.iil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, arr_s, expression0);
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, String[] arr_s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, float f1, float f2, long v) {
        this.cuG();
        this.ibD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, v);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidGesturesManager androidGesturesManager0, boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline polyline0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraUpdate0, v, null);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, int v, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, int v, boolean z) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, int v, boolean z, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdate cameraUpdate0, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnnotationManager annotationManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindowAdapter mapboxMap$InfoWindowAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraIdleListener mapboxMap$OnCameraIdleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveCanceledListener mapboxMap$OnCameraMoveCanceledListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveListener mapboxMap$OnCameraMoveListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveStartedListener mapboxMap$OnCameraMoveStartedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener mapboxMap$OnFlingListener0) {
        this.iiC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnFlingListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowClickListener mapboxMap$OnInfoWindowClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowCloseListener mapboxMap$OnInfoWindowCloseListener0) {
        this.ihx.cts().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnInfoWindowCloseListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowLongClickListener mapboxMap$OnInfoWindowLongClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener mapboxMap$OnMapClickListener0) {
        this.iiC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnMapClickListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener mapboxMap$OnMapLongClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerClickListener mapboxMap$OnMarkerClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener mapboxMap$OnMoveListener0) {
        this.iiC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnMoveListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPolygonClickListener mapboxMap$OnPolygonClickListener0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPolylineClickListener mapboxMap$OnPolylineClickListener0) {
        this.ihx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnPolylineClickListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener mapboxMap$OnRotateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener mapboxMap$OnScaleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SnapshotReadyCallback mapboxMap$SnapshotReadyCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(style$Builder0, null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0, OnStyleLoaded style$OnStyleLoaded0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnStyleLoaded style$OnStyleLoaded0) {
        if(this.gYR != null && (this.gYR.cvp())) {
            style$OnStyleLoaded0.onStyleLoaded(this.gYR);
            return;
        }
        this.iiD.add(style$OnStyleLoaded0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionDefinition offlineRegionDefinition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionDefinition offlineRegionDefinition0, OnStyleLoaded style$OnStyleLoaded0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, OnStyleLoaded style$OnStyleLoaded0) {
    }

    public void Zz(long v) {
    }

    public Annotation Zzz(long v) {
    }

    public Projection bUS() {
    }

    public Style bVs() {
    }

    @Deprecated
    public void clear() {
        this.ihx.cto();
    }

    @Deprecated
    public int[] cpR() {
        return this.gYL.cvv();
    }

    void crg() {
    }

    public InfoWindowAdapter ctI() {
    }

    public boolean ctJ() {
    }

    public OnInfoWindowClickListener ctK() {
    }

    public OnInfoWindowLongClickListener ctL() {
        return this.ihx.cts().ctL();
    }

    public OnInfoWindowCloseListener ctM() {
    }

    public AndroidGesturesManager ctV() {
    }

    public void cto() {
    }

    @Deprecated
    public void ctq() {
        this.ihx.ctq();
    }

    public List ctr() {
    }

    public boolean cuA() {
    }

    public void cuB() {
    }

    void cuC() {
        if(this.iil.isDestroyed()) {
            return;
        }
        Style style0 = this.gYR;
        if(style0 == null) {
            MapStrictMode.pG("No style to provide.");
        }
        else {
            style0.onDidFinishLoadingStyle();
            this.iiG.crg();
            OnStyleLoaded style$OnStyleLoaded0 = this.iiF;
            if(style$OnStyleLoaded0 != null) {
                style$OnStyleLoaded0.onStyleLoaded(this.gYR);
            }
            for(Object object0: this.iiD) {
                ((OnStyleLoaded)object0).onStyleLoaded(this.gYR);
            }
        }
        this.iiF = null;
        this.iiD.clear();
    }

    OnFpsChangedListener cuD() {
    }

    public LocationComponent cuE() {
    }

    Transform cuF() {
    }

    private void cuG() {
        for(Object object0: this.iiE) {
            ((OnDeveloperAnimationListener)object0).crs();
        }
    }

    public void cuh() {
    }

    public void cuj() {
        this.iil.cuj();
    }

    void cuk() {
    }

    void cul() {
        this.ibD.cvI();
    }

    void cum() {
    }

    void cun() {
    }

    void cuo() {
    }

    long cup() {
        return this.iil.getNativePtr();
    }

    public boolean cuq() {
    }

    public int cur() {
    }

    public double cus() {
    }

    public double cut() {
        return this.ibD.getMaxZoom();
    }

    public double cuu() {
    }

    public double cuv() {
    }

    public UiSettings cuw() {
    }

    public void cux() {
    }

    public final CameraPosition cuy() {
    }

    public void cuz() {
        this.cuG();
        this.ibD.cuz();
    }

    @Deprecated
    public void dO(List list0) {
        this.ihx.dO(list0);
    }

    public List dP(List list0) {
    }

    public List dQ(List list0) {
    }

    public List dR(List list0) {
    }

    public List getAnnotations() {
    }

    public float getHeight() {
        return this.gYL.getHeight();
    }

    public List getPolygons() {
    }

    public List getPolylines() {
    }

    public float getWidth() {
    }

    public void nA(boolean z) {
    }

    public void nB(boolean z) {
        this.iiH = z;
        this.iil.setDebug(z);
    }

    @Deprecated
    public void nz(boolean z) {
        this.ihx.cts().nz(z);
    }

    void onDestroy() {
    }

    void onRestoreInstanceState(Bundle bundle0) {
    }

    void onSaveInstanceState(Bundle bundle0) {
    }

    void onStart() {
        this.started = true;
        this.iiG.onStart();
    }

    void onStop() {
    }

    public void qn(String s) {
    }

    public void setCameraPosition(CameraPosition cameraPosition0) {
    }

    public void setOnFpsChangedListener(OnFpsChangedListener mapboxMap$OnFpsChangedListener0) {
    }

    public void setPadding(int v, int v1, int v2, int v3) {
    }

    public List ua() {
    }
}

