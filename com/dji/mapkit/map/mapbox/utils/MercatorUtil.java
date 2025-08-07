package com.dji.mapkit.map.mapbox.utils;

import android.graphics.Point;
import com.dji.mapkit.core.models.DJILatLng;
import kotlin.jvm.internal.Intrinsics;

public final class MercatorUtil {
    private static final int SIZE;
    private static final double hdu;
    private static final int[] hdv;
    private static final double[] hdw;
    private static final double[] hdx;
    private static final int[] hdy;
    public static final MercatorUtil hdz;

    static {
    }

    private final Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    private final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1, int v) {
    }

    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJILatLng0, "leftBottom");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJILatLng1, "rightTop");
        if(v <= v1) {
            int v2 = 0;
            while(true) {
                int[] arr_v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, dJILatLng1, v);
                v2 += (arr_v[2] - (arr_v[0] - 1)) * (arr_v[3] - (arr_v[1] - 1));
                if(v == v1) {
                    return v2;
                }
                ++v;
            }
            return v2;
        }
        return 0;
    }
}

