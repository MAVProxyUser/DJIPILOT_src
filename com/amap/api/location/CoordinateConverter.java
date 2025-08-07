package com.amap.api.location;

import android.content.Context;
import com.loc.et;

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
            return (CoordType)Enum.valueOf(CoordType.class, s);
        }

        public static CoordType[] values() {
        }
    }

    DPoint a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private Context j;
    private CoordType k;
    private DPoint l;

    static {
    }

    public CoordinateConverter(Context context0) {
    }

    public static float calculateLineDistance(DPoint dPoint0, DPoint dPoint1) {
        try {
            return et.a(dPoint0, dPoint1);
        }
        catch(Throwable unused_ex) {
            return 0.0f;
        }
    }

    public DPoint convert() throws Exception {
    }

    public CoordinateConverter coord(DPoint dPoint0) throws Exception {
    }

    public CoordinateConverter from(CoordType coordinateConverter$CoordType0) {
    }

    public static boolean isAMapDataAvailable(double f, double f1) {
    }

    final class com.amap.api.location.CoordinateConverter.1 {
        static final int[] a;

        static {
        }
    }

}

