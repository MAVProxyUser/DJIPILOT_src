package com.dji.mapkit.map.mapbox.core;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.camera.DJICameraUpdate;
import com.dji.mapkit.core.maps.DJIBaseMap;
import com.dji.mapkit.core.maps.DJIMap.InfoWindowAdapter;
import com.dji.mapkit.core.maps.DJIMap.MapType;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerDragListener;
import com.dji.mapkit.core.maps.DJIProjection;
import com.dji.mapkit.core.maps.DJIUiSettings;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJICircle;
import com.dji.mapkit.core.models.annotations.DJICircleOptions;
import com.dji.mapkit.core.models.annotations.DJIGroupCircle;
import com.dji.mapkit.core.models.annotations.DJIGroupCircleOptions;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygon;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import com.dji.mapkit.map.mapbox.MapboxProjection;
import com.dji.mapkit.map.mapbox.MapboxUISettings;
import com.dji.mapkit.map.mapbox.annotation.AnnotationUtilsKt;
import com.dji.mapkit.map.mapbox.annotation.MapboxCircle;
import com.dji.mapkit.map.mapbox.controller.CustomLineManager;
import com.dji.mapkit.map.mapbox.controller.LayerManager;
import com.dji.mapkit.map.mapbox.plugin.Fill;
import com.dji.mapkit.map.mapbox.plugin.FillManager;
import com.dji.mapkit.map.mapbox.plugin.Line;
import com.dji.mapkit.map.mapbox.utils.TransformUtil;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style.OnStyleLoaded;
import com.mapbox.mapboxsdk.maps.Style;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MapboxMapDelegate extends DJIBaseMap implements View.OnTouchListener, OnStyleLoaded {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    public final class MapboxGestureListener extends GestureDetector.SimpleOnGestureListener {
        final MapboxMapDelegate gZI;
        private boolean gZJ;
        private int gZK;

        public MapboxGestureListener(MapboxMapDelegate mapboxMapDelegate0) {
        }

        private final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, PointF pointF0) {
        }

        private final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0, PointF pointF0) {
        }

        public final int bVA() {
        }

        public final boolean bVz() {
        }

        public final void mt(boolean z) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }

        public final void yJ(int v) {
        }
    }

    public static final String TAG;
    private final Context context;
    private Style gYR;
    private final LayerManager gYS;
    private final MapboxGestureListener gZD;
    private final GestureDetectorCompat gZE;
    private MapboxMarkerMoveInterceptor gZF;
    public static final int gZG;
    public static final Companion gZH;
    private final MapboxMapView gZx;
    private final MapboxMap gZy;

    static {
    }

    public MapboxMapDelegate(Context context0, MapboxMapView mapboxMapView0, MapboxMap mapboxMap0, Style style0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(mapboxMapView0, "mapView");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(mapboxMap0, "mapboxMap");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(style0, "style");
        super();
        this.context = context0;
        this.gZx = mapboxMapView0;
        this.gZy = mapboxMap0;
        this.gYR = style0;
        this.gYS = new LayerManager(this.gZx, this.gZy, this.gYR);
        this.gZD = new MapboxGestureListener(this);
        this.gZE = new GestureDetectorCompat(this.context, this.gZD);
        OnMapClickListener mapboxMap$OnMapClickListener0 = new MapboxMapDelegate..special..inlined.apply.lambda.1(this);
        this.gZy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnMapClickListener0);
        OnCameraMoveListener mapboxMap$OnCameraMoveListener0 = new MapboxMapDelegate..special..inlined.apply.lambda.2(this);
        this.gZy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$OnCameraMoveListener0);
        this.gZy.Illllllllllllllllllllllllll(18.0);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0, DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJICircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapType dJIMap$MapType0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0, DJIMarker dJIMarker0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0, List list0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJICircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJICircleOptions0, "options");
        DJILatLng dJILatLng0 = dJICircleOptions0.bRq();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, "options.center");
        List list0 = AnnotationUtilsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransformUtil.Illlllllllllllllllllll(dJILatLng0), dJICircleOptions0.getRadius());
        FillManager fillManager0 = this.gYS.yG(((int)dJICircleOptions0.getZIndex()));
        CustomLineManager customLineManager0 = this.gYS.yF(((int)dJICircleOptions0.getZIndex()));
        Fill fill0 = AnnotationUtilsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fillManager0, dJICircleOptions0, list0);
        Line line0 = AnnotationUtilsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customLineManager0, dJICircleOptions0, list0);
        MapboxCircle mapboxCircle0 = new MapboxCircle(this.gYR, this.gYS, fillManager0, fill0, customLineManager0, line0, dJICircleOptions0);
        this.gYS.bVn().add(mapboxCircle0);
        return mapboxCircle0;
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIPolygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolygonOptions dJIPolygonOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIPolyline Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolylineOptions dJIPolylineOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate dJICameraUpdate0) {
    }

    public static final LayerManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0, List list0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0, DJIMarker dJIMarker0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapDelegate mapboxMapDelegate0, LatLng latLng0) {
    }

    private final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIGroupCircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGroupCircleOptions dJIGroupCircleOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarkerOptions dJIMarkerOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapScreenShotListener mapScreenShotListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate dJICameraUpdate0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindowAdapter dJIMap$InfoWindowAdapter0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIBaseMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerDragListener dJIMap$OnMarkerDragListener0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMarkerMoveInterceptor mapboxMarkerMoveInterceptor0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public Object bRt() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJICameraPosition bRu() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIUiSettings bRv() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIProjection bRw() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIBaseMap
    public void bSl() {
        super.bSl();
        this.gZx.setTouchListener(((View.OnTouchListener)0));
    }

    @Override  // com.dji.mapkit.core.maps.DJIBaseMap
    public void bSo() {
    }

    public final String bVo() {
    }

    public final MapboxMarkerMoveInterceptor bVt() {
        return this.gZF;
    }

    private final void bVu() {
    }

    public MapboxMap bVv() {
    }

    public MapboxUISettings bVw() {
    }

    public MapboxProjection bVx() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void clear() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Style$OnStyleLoaded
    public void onStyleLoaded(Style style0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(style0, "style");
        this.gYR = style0;
        this.gYS.onStyleLoaded(style0);
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void setMapType(int v) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIBaseMap
    public void setOnMarkerClickListener(OnMarkerClickListener dJIMap$OnMarkerClickListener0) {
        super.setOnMarkerClickListener(dJIMap$OnMarkerClickListener0);
        this.gZx.setTouchListener(this);
    }
}

