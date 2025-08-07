package com.autonavi.amap.mapcore;

import android.graphics.Point;

public class VirtualEarthProjection {
    public static final double EARTH_CIRCUMFERENCE_IN_METERS;
    public static final int EARTH_RADIUS_IN_METERS;
    private static final int KMA_MAX_MAP_SIZE;
    private static final double K_EARTH_CIRCLE;
    private static final double K_EARTH_CIRCLE_2;
    public static final int MAXZOOMLEVEL;
    public static final double MAX_LATITUDE;
    public static final double MAX_LONGITUDE;
    public static final double MIN_LATITUDE;
    public static final double MIN_LONGITUDE;
    public static final int PIXELS_PER_TILE;
    public static final int TILE_SPLIT_LEVEL;

    public static double clip(double f, double f1, double f2) {
        return Math.min(Math.max(f, f1), f2);
    }

    private static double degToRad(double f) {
    }

    public static Point latLongToPixels(double f, double f1, int v) {
        Point point0 = new Point();
        double f2 = Math.sin(VirtualEarthProjection.clip(f, -85.051129, 85.051129) * 0.017453);
        point0.x = (int)((VirtualEarthProjection.clip(f1, -360.0, 360.0) * 0.017453 * 6378137.0 + 20037508.0) / 0.149291);
        point0.y = (int)((20037508.0 - Math.log((f2 + 1.0) / (1.0 - f2)) * 6378137.0 / 2.0) / 0.149291);
        return point0;
    }

    public static Point latLongToPixels(int v, int v1, int v2) {
    }

    public static DPoint latLongToPixelsDouble(double f, double f1, int v) {
    }

    public static DPoint pixelsToLatLong(double f, double f1, int v) {
    }

    public static DPoint pixelsToLatLong(long v, long v1, int v2) {
        DPoint dPoint0 = DPoint.obtain();
        dPoint0.x = (((double)v) * 0.149291 - 20037508.0) / 6378137.0 * 57.29578;
        double f = Math.exp((20037508.0 - ((double)v1) * 0.149291) / 6378137.0 * 2.0);
        dPoint0.y = VirtualEarthProjection.radToDeg(Math.asin((f - 1.0) / (f + 1.0)));
        return dPoint0;
    }

    private static double radToDeg(double f) {
    }
}

