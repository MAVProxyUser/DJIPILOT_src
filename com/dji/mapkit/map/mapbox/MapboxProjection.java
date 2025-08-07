package com.dji.mapkit.map.mapbox;

import android.graphics.Point;
import android.graphics.PointF;
import com.dji.mapkit.core.maps.DJIProjection;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.map.mapbox.utils.TransformUtil;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.Projection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

public final class MapboxProjection implements DJIProjection {
    private final Projection gYL;

    public MapboxProjection(Projection projection0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIProjection
    public Point Kkkkkkkkkkkkk(DJILatLng dJILatLng0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJILatLng0, "location");
        LatLng latLng0 = TransformUtil.Illlllllllllllllllllll(dJILatLng0);
        PointF pointF0 = this.gYL.Wwwwwwwwwww(latLng0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(pointF0, "projection.toScreenLocat…(fromDJILatLng(location))");
        return new Point(MathKt.eK(pointF0.x), MathKt.eK(pointF0.y));
    }

    @Override  // com.dji.mapkit.core.maps.DJIProjection
    public DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public final Projection bUS() {
        return this.gYL;
    }
}

