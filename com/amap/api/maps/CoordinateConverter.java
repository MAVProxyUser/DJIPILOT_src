package com.amap.api.maps;

import android.content.Context;
import com.amap.api.maps.model.LatLng;

public class CoordinateConverter {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CoordType extends Enum {
        public static final enum CoordType ALIYUN;
        public static final enum CoordType BAIDU;
        public static final enum CoordType GOOGLE;
        public static final enum CoordType GPS;
        public static final enum CoordType MAPABC;
        public static final enum CoordType MAPBAR;
        public static final enum CoordType SOSOMAP;
        private static final CoordType[] a;

        static {
        }

        private CoordType(String s, int v) {
        }

        public static CoordType valueOf(String s) {
        }

        public static CoordType[] values() {
            return (CoordType[])CoordType.a.clone();
        }
    }

    private Context a;
    private CoordType b;
    private LatLng c;

    public CoordinateConverter(Context context0) {
    }

    public LatLng convert() {
    }

    public CoordinateConverter coord(LatLng latLng0) {
    }

    public CoordinateConverter from(CoordType coordinateConverter$CoordType0) {
        this.b = coordinateConverter$CoordType0;
        return this;
    }

    public static boolean isAMapDataAvailable(double f, double f1) {
    }

    class com.amap.api.maps.CoordinateConverter.1 {
        static final int[] a;

        static {
        }
    }

}

