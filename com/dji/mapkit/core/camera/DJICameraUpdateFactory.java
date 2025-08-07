package com.dji.mapkit.core.camera;

import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.DJILatLngBounds;

public final class DJICameraUpdateFactory {
    public static final class CameraBoundsUpdate implements DJICameraUpdate {
        private DJILatLngBounds gTZ;
        private int gUa;
        private int height;
        private int padding;
        private int paddingBottom;
        private int paddingLeft;
        private int paddingRight;
        private int paddingTop;
        private int width;

        CameraBoundsUpdate(DJILatLngBounds dJILatLngBounds0, int v, int v1, int v2, int v3) {
        }

        CameraBoundsUpdate(DJILatLngBounds dJILatLngBounds0, int v, int v1, int v2, int v3, int v4) {
            this.padding = -1;
            this.gTZ = dJILatLngBounds0;
            this.paddingTop = v;
            this.paddingRight = v1;
            this.paddingBottom = v2;
            this.paddingLeft = v3;
            this.gUa = v4;
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public DJICameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0) {
            return null;
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public DJILatLng bSi() {
            return null;
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public float bSj() {
        }

        public DJILatLngBounds bSk() {
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public float getBearing() {
        }

        public int getHeight() {
        }

        public int getPadding() {
            return this.padding;
        }

        public int getPaddingBottom() {
        }

        public int getPaddingLeft() {
        }

        public int getPaddingRight() {
        }

        public int getPaddingTop() {
        }

        public int getWidth() {
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public float getZoom() {
        }
    }

    public static final class CameraPositionUpdate implements DJICameraUpdate {
        private final float bearing;
        private final DJILatLng gUb;
        private final float tilt;
        private final float zoom;

        public CameraPositionUpdate(DJILatLng dJILatLng0, float f, float f1, float f2) {
            this.gUb = dJILatLng0;
            this.zoom = f;
            this.tilt = f1;
            this.bearing = f2;
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public DJICameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0) {
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public DJILatLng bSi() {
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public float bSj() {
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public float getBearing() {
        }

        @Override  // com.dji.mapkit.core.camera.DJICameraUpdate
        public float getZoom() {
            return this.zoom;
        }
    }

    public static DJICameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
    }

    public static DJICameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLngBounds dJILatLngBounds0, int v) {
    }

    public static DJICameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLngBounds dJILatLngBounds0, int v, int v1) {
    }

    public static DJICameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLngBounds dJILatLngBounds0, int v, int v1, int v2) {
    }

    public static DJICameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLngBounds dJILatLngBounds0, int v, int v1, int v2, int v3) {
    }

    public static DJICameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLngBounds dJILatLngBounds0, int v, int v1, int v2, int v3, int v4) {
    }
}

