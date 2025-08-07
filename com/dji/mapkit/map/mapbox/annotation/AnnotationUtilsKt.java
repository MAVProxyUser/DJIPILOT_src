package com.dji.mapkit.map.mapbox.annotation;

import android.graphics.Bitmap;
import androidx.collection.LruCache;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJICircleOptions;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import com.dji.mapkit.map.mapbox.annotation.options.MarkerDescriptor;
import com.dji.mapkit.map.mapbox.annotation.options.PolylineDescriptor;
import com.dji.mapkit.map.mapbox.controller.CustomLineManager;
import com.dji.mapkit.map.mapbox.controller.LayerManager;
import com.dji.mapkit.map.mapbox.plugin.Circle;
import com.dji.mapkit.map.mapbox.plugin.CircleManager;
import com.dji.mapkit.map.mapbox.plugin.CircleOptions;
import com.dji.mapkit.map.mapbox.plugin.Fill;
import com.dji.mapkit.map.mapbox.plugin.FillManager;
import com.dji.mapkit.map.mapbox.plugin.FillOptions;
import com.dji.mapkit.map.mapbox.plugin.Line;
import com.dji.mapkit.map.mapbox.plugin.LineManager;
import com.dji.mapkit.map.mapbox.plugin.LineOptions;
import com.dji.mapkit.map.mapbox.plugin.Symbol;
import com.dji.mapkit.map.mapbox.plugin.SymbolManager;
import com.dji.mapkit.map.mapbox.plugin.SymbolOptions;
import com.mapbox.mapboxsdk.geometry.LatLng;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class AnnotationUtilsKt {
    private static final String gYN;
    private static final double gYO;
    private static int gYP;
    private static final LruCache gYQ;

    static {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    public static final PolylineDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolylineOptions dJIPolylineOptions0) {
    }

    public static final CircleOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0) {
    }

    public static final FillOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolygonOptions dJIPolygonOptions0) {
    }

    public static final FillOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0, List list0) {
    }

    public static final MarkerDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, MarkerDescriptor markerDescriptor0) {
    }

    public static final MarkerDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarkerOptions dJIMarkerOptions0, Bitmap bitmap0) {
    }

    public static final Circle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CircleManager circleManager0, DJICircleOptions dJICircleOptions0) {
    }

    public static final Fill Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayerManager layerManager0, DJIPolygonOptions dJIPolygonOptions0) {
    }

    public static final Fill Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillManager fillManager0, DJICircleOptions dJICircleOptions0, List list0) {
    }

    public static final Fill Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillManager fillManager0, DJIPolygonOptions dJIPolygonOptions0) {
    }

    public static final Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomLineManager customLineManager0, PolylineDescriptor polylineDescriptor0, boolean z) {
    }

    public static Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomLineManager customLineManager0, PolylineDescriptor polylineDescriptor0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        return AnnotationUtilsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customLineManager0, polylineDescriptor0, z);
    }

    public static final Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineManager lineManager0, DJICircleOptions dJICircleOptions0, List list0) {
    }

    public static final LineOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0, List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJICircleOptions0, "options");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(list0, "points");
        LineOptions lineOptions0 = new LineOptions().dB(list0).nM(AnnotationUtilsKt.yD(dJICircleOptions0.getStrokeColor())).Illllllll(Float.valueOf(dJICircleOptions0.getStrokeWidth()));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(lineOptions0, "LineOptions()\n        .w…idth(options.strokeWidth)");
        return lineOptions0;
    }

    public static final LineOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolylineDescriptor polylineDescriptor0) {
    }

    public static final Symbol Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayerManager layerManager0, SymbolManager symbolManager0, MarkerDescriptor markerDescriptor0) {
    }

    public static final SymbolOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerDescriptor markerDescriptor0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, double f) {
    }

    private static final int bUU() {
    }

    private static final String bUV() {
    }

    public static final List dv(List list0) {
    }

    public static final String yD(int v) {
    }
}

