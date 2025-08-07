package com.dji.mapkit.core.maps;

import android.view.View;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.callback.OnCameraChangeListener;
import com.dji.mapkit.core.camera.DJICameraUpdate;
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

public interface DJIMap {
    public interface InfoWindowAdapter {
        View Wwwwwwwwwwwwwwwwwww(DJIMarker arg1);

        View Wwwwwwwwwwwwwwwwwwww(DJIMarker arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MapType extends Enum {
        public static final enum MapType Hybrid;
        public static final enum MapType Normal;
        public static final enum MapType Satellite;
        private static final MapType[] gUm;
        int value;

        static {
        }

        private MapType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public int getValue() {
        }

        public static MapType valueOf(String s) {
        }

        public static MapType[] values() {
        }
    }

    public interface OnInfoWindowClickListener {
        void Wwwwwwwwwwwwwwwwwwwww(DJIMarker arg1);
    }

    public interface OnMapClickListener {
        void onMapClick(DJILatLng arg1);
    }

    public interface OnMapLongClickListener {
        void Kkkkkkkkk(DJILatLng arg1);
    }

    public interface OnMarkerClickListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker arg1);
    }

    public interface OnMarkerDragListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker arg1);
    }

    public static final int MAP_TYPE_NIGHT;
    public static final int MAP_TYPE_NORMAL;
    public static final int MAP_TYPE_SATELLITE;
    public static final int gUk;
    public static final int gUl;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition arg1);

    DJICircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapType arg1);

    DJICircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions arg1);

    DJIPolygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolygonOptions arg1);

    DJIPolyline Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolylineOptions arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraChangeListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerDragListener arg1);

    DJIGroupCircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGroupCircleOptions arg1);

    DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarkerOptions arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapScreenShotListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraChangeListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindowAdapter arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowClickListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerClickListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerDragListener arg1);

    Object bRt();

    DJICameraPosition bRu();

    DJIUiSettings bRv();

    DJIProjection bRw();

    void bSl();

    void bSm();

    void bSn();

    void bSo();

    void bSp();

    void clear();

    void setMapType(int arg1);

    void setOnMarkerClickListener(OnMarkerClickListener arg1);
}

