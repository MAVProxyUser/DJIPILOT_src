package com.mapbox.mapboxsdk.camera;

import android.graphics.Point;
import android.graphics.PointF;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import java.util.Arrays;

public final class CameraUpdateFactory {
    static final class CameraBoundsUpdate implements CameraUpdate {
        static final boolean $assertionsDisabled;
        private final LatLngBounds bounds;
        private final int[] hZk;
        private final Double hZl;
        private final Double hZm;

        static {
        }

        CameraBoundsUpdate(LatLngBounds latLngBounds0, Double double0, Double double1, int v, int v1, int v2, int v3) {
        }

        CameraBoundsUpdate(LatLngBounds latLngBounds0, Double double0, Double double1, int[] arr_v) {
        }

        @Override  // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
        }

        public int[] cpR() {
            return this.hZk;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(object0 != null && this.getClass() == object0.getClass()) {
                return this.bounds.equals(((CameraBoundsUpdate)object0).bounds) ? Arrays.equals(this.hZk, ((CameraBoundsUpdate)object0).hZk) : false;
            }
            return false;
        }

        public LatLngBounds getBounds() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static final class CameraMoveUpdate implements CameraUpdate {
        private float x;
        private float y;

        CameraMoveUpdate(float f, float f1) {
            this.x = f;
            this.y = f1;
        }

        @Override  // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(object0 != null && this.getClass() == object0.getClass()) {
                return Float.compare(((CameraMoveUpdate)object0).x, this.x) != 0 ? false : Float.compare(((CameraMoveUpdate)object0).y, this.y) == 0;
            }
            return false;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static final class CameraPositionUpdate implements CameraUpdate {
        private final double bearing;
        private final double[] padding;
        private final LatLng target;
        private final double tilt;
        private final double zoom;

        CameraPositionUpdate(double f, LatLng latLng0, double f1, double f2, double[] arr_f) {
        }

        @Override  // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
        }

        public LatLng cpS() {
        }

        public double cpT() {
        }

        public double cpU() {
        }

        public double cpV() {
        }

        public double[] cpW() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            long v = Double.doubleToLongBits(this.bearing);
            long v1 = Double.doubleToLongBits(this.tilt);
            long v2 = Double.doubleToLongBits(this.zoom);
            return (((((int)(v ^ v >>> 0x20)) * 0x1F + (this.target == null ? 0 : this.target.hashCode())) * 0x1F + ((int)(v1 ^ v1 >>> 0x20))) * 0x1F + ((int)(v2 ^ v2 >>> 0x20))) * 0x1F + Arrays.hashCode(this.padding);
        }

        @Override
        public String toString() {
        }
    }

    static final class ZoomUpdate implements CameraUpdate {
        static final int hZn;
        static final int hZo;
        static final int hZp;
        static final int hZq;
        static final int hZr;
        private final int type;
        private float x;
        private float y;
        private final double zoom;

        ZoomUpdate(double f, float f1, float f2) {
            this.type = 4;
            this.zoom = f;
            this.x = f1;
            this.y = f2;
        }

        ZoomUpdate(int v) {
        }

        ZoomUpdate(int v, double f) {
        }

        double Kkkkkkkkkkk(double f) {
        }

        @Override  // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
            CameraPosition cameraPosition0 = mapboxMap0.cuy();
            return this.getType() == 4 ? new Builder(cameraPosition0).Kkkkkkkkkkkkkkkk(this.Kkkkkkkkkkk(cameraPosition0.zoom)).Wwwwwwwwwwwwwwwwwwwwww(mapboxMap0.bUS().Wwwwwwwwwwwww(new PointF(this.getX(), this.getY()))).cpO() : new Builder(cameraPosition0).Kkkkkkkkkkkkkkkk(this.Kkkkkkkkkkk(cameraPosition0.zoom)).cpO();
        }

        public double cpV() {
            return this.zoom;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(object0 != null && this.getClass() == object0.getClass()) {
                if(this.type != ((ZoomUpdate)object0).type) {
                    return false;
                }
                if(Double.compare(((ZoomUpdate)object0).zoom, this.zoom) != 0) {
                    return false;
                }
                return Float.compare(((ZoomUpdate)object0).x, this.x) != 0 ? false : Float.compare(((ZoomUpdate)object0).y, this.y) == 0;
            }
            return false;
        }

        public int getType() {
        }

        public float getX() {
            return this.x;
        }

        public float getY() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    public static CameraUpdate Kkkkkkkkkkkk(double f) {
    }

    public static CameraUpdate Kkkkkkkkkkkkk(double f) {
    }

    public static CameraUpdate Kkkkkkkkkkkkkk(double f) {
        return new ZoomUpdate(3, f);
    }

    public static CameraUpdate Kkkkkkkkkkkkkkk(double f) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, double f) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, Point point0) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, double f, double f1, double f2, double f3) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, double f, double f1, int v) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, double f, double f1, int v, int v1, int v2, int v3) {
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, int v) {
        return CameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(latLngBounds0, v, v, v, v);
    }

    public static CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, int v, int v1, int v2, int v3) {
        return new CameraBoundsUpdate(latLngBounds0, null, null, v, v1, v2, v3);
    }

    public static CameraUpdate cpP() {
    }

    public static CameraUpdate cpQ() {
    }
}

