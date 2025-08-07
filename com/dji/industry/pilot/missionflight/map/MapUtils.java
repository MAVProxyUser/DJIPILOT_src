package com.dji.industry.pilot.missionflight.map;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.media.FileUtils;
import com.dji.mapkit.core.models.DJILatLng;
import io.reactivex.CompletableEmitter;
import java.util.ArrayList;
import java.util.List;

public final class MapUtils {
    private static Handler aFA;
    public static final String fAX;
    public static final String fAY;
    public static final String fAZ;
    private static final String fBa;

    static {
        MapUtils.aFA = new Handler(Looper.getMainLooper());
    }

    public static boolean Lllll(String s, String s1) {
        return FileUtils.renameFile(s, s1);
    }

    public static void Llllll(String s, String s1) {
    }

    public static ArrayList U(List list0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, float f) {
    }

    public static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
        return new DJILatLng((dJILatLng0.latitude + dJILatLng1.latitude) / 2.0, (dJILatLng0.longitude + dJILatLng1.longitude) / 2.0);
    }

    public static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJILatLng dJILatLng0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletableEmitter completableEmitter0) throws Exception {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, float f, boolean z1) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, float f, boolean z1) {
        View view0 = LayoutInflater.from(Pandora.getContext()).inflate(0x7F0D030B, null);  // layout:strip_point_marker_style_layout
        ImageView imageView0 = (ImageView)view0.findViewById(0x7F0A05AD);  // id:image_content
        if(z1) {
            imageView0.setImageResource((z ? 0x7F080551 : 0x7F08054D));  // drawable:ic_waypoint_selected
        }
        else {
            imageView0.setImageResource((z ? 0x7F08062C : 0x7F080629));  // drawable:mission_edit_waypoint_selected
        }
        imageView0.setRotation(f);
        view0.destroyDrawingCache();
        view0.measure(0, 0);
        view0.layout(0, 0, view0.getMeasuredWidth(), view0.getMeasuredHeight());
        view0.setDrawingCacheEnabled(true);
        return view0.getDrawingCache(true);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CompletableEmitter completableEmitter0) throws Exception {
    }

    public static int bmP() {
    }

    public static Handler bmQ() {
        return MapUtils.aFA;
    }

    public static String bmR() {
    }

    public static boolean bmS() {
    }

    public static void jF(String s) {
    }

    public static String jG(String s) {
        return MapUtils.bmR() + '/' + s + ".jpg";
    }

    public static String jH(String s) {
    }

    public static void lambda$92QQ3XPJ23QgXrrq8DW_kQsWtmU(String s, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$kZd6S34Z4PPY3yANmdNZ82QKI8k(String s, String s1, CompletableEmitter completableEmitter0) {
    }

    class com.dji.industry.pilot.missionflight.map.MapUtils.1 {
        static final int[] fBb;

        static {
        }
    }

}

