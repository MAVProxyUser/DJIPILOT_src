package com.dji.mapkit.map.mapbox.utils;

import android.content.Context;
import com.dji.mapkit.core.maps.DJIMap.MapType;
import com.mapbox.mapboxsdk.maps.Style.Builder;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.RasterLayer;
import com.mapbox.mapboxsdk.style.sources.RasterSource;
import com.mapbox.mapboxsdk.style.sources.Source;
import com.mapbox.mapboxsdk.style.sources.TileSet;

public class MapboxUtils {
    private static final String TAG;

    public static Builder Wwww(int v, String s) {
    }

    public static Builder Wwwww(int v, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0, int v) {
    }

    public static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapType dJIMap$MapType0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0, String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        String[] arr_s = new String[1];
        Boolean boolean0 = Boolean.valueOf(false);
        arr_s[0] = s1;
        TileSet tileSet0 = new TileSet(s, arr_s);
        tileSet0.setMaxZoom(18.0f);
        RasterSource rasterSource0 = new RasterSource(s2, tileSet0, 0x100);
        rasterSource0.setVolatile(boolean0);
        TileSet tileSet1 = new TileSet(s, new String[]{s3});
        tileSet1.setMaxZoom(18.0f);
        RasterSource rasterSource1 = new RasterSource(s4, tileSet1, 0x100);
        rasterSource1.setVolatile(boolean0);
        style$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Source[]{rasterSource0, rasterSource1});
        style$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Layer[]{new RasterLayer(s5, rasterSource0.getId()), new RasterLayer(s6, rasterSource1.getId())});
    }

    private static boolean bXY() {
    }

    public static String br(Context context0) {
    }

    class com.dji.mapkit.map.mapbox.utils.MapboxUtils.1 {
        static final int[] gRZ;

        static {
            com.dji.mapkit.map.mapbox.utils.MapboxUtils.1.gRZ = new int[MapType.values().length];
            try {
                com.dji.mapkit.map.mapbox.utils.MapboxUtils.1.gRZ[MapType.Satellite.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.mapkit.map.mapbox.utils.MapboxUtils.1.gRZ[MapType.Hybrid.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.mapkit.map.mapbox.utils.MapboxUtils.1.gRZ[MapType.Normal.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

