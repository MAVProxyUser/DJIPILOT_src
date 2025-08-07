package com.mapbox.mapboxsdk.location.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import java.util.ArrayList;

public class PermissionsManager {
    private static final String LOG_TAG;
    private static final String igd;
    private static final String ige;
    private static final String igf;
    private final int igg;
    private PermissionsListener igh;

    public PermissionsManager(PermissionsListener permissionsListener0) {
    }

    private static boolean Kkkkkkkkk(Context context0, String s) {
    }

    public void Kkkkkkkkkkkkk(Activity activity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String[] arr_s) {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            if(ActivityCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity0, s)) {
                arrayList0.add(s);
            }
        }
        if(this.igh != null && arrayList0.size() > 0) {
            this.igh.dM(arrayList0);
        }
        ActivityCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity0, arr_s, 0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PermissionsListener permissionsListener0) {
    }

    private static boolean bJ(Context context0) {
        return PermissionsManager.Kkkkkkkkk(context0, "android.permission.ACCESS_COARSE_LOCATION");
    }

    private static boolean bK(Context context0) {
        return PermissionsManager.Kkkkkkkkk(context0, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static boolean bL(Context context0) {
    }

    public static boolean bM(Context context0) {
    }

    public PermissionsListener ctl() {
    }

    public static boolean ctm() {
    }

    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }
}

