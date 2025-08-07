package com.dji.industry.pilot.utils;

import android.content.Context;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.manualflight.BaseFpvActivity;
import com.dji.industry.pilot.manualflight.camera.CameraWM246UserGuideFragment;
import dji.internal.logics.CommonUtil;

public class CameraWM246UserGuideEx {
    private static final String gCY;
    private static final String gCZ;
    private static final String gDa;

    public static boolean Kkkkkkkkk(Context context0, int v) {
        if((CameraWM246UserGuideEx.xf(v)) && ((context0 instanceof BaseFpvActivity)) && !((BaseFpvActivity)context0).aZm()) {
            CameraWM246UserGuideEx.lh(false);
            CameraWM246UserGuideFragment.Wwwwwwwwwwwwwwwwwwwwwwwww(true, v).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseFpvActivity)context0).getSupportFragmentManager());
            return true;
        }
        return false;
    }

    public static void Mmm(Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
        if(CommonUtil.is245ZoomCamera(v)) {
            SharedPreferencesUtil.putBoolean("first_time_to_show_wm245_user_guide", z, true);
            return;
        }
        if(CommonUtil.isDualLight245Camera(v)) {
            SharedPreferencesUtil.putBoolean("first_time_to_show_wm246_user_guide", z, true);
        }
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, boolean z1, int v) {
    }

    public static void lh(boolean z) {
    }

    public static boolean xe(int v) {
    }

    public static boolean xf(int v) {
        return !CommonUtil.isDualLight245Camera(v) || !CommonUtil.isWM247Camera(v) ? false : SharedPreferencesUtil.getBoolean("first_time_to_show_wm246_msx_guide", true, true);
    }
}

