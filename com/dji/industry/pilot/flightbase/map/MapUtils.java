package com.dji.industry.pilot.flightbase.map;

import android.content.Context;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.utils.CountryUtils;
import com.dji.mapkit.core.Mapkit;
import com.dji.mapkit.core.MapkitOptions.Builder;
import com.dji.mapkit.core.MapkitOptions;
import com.mapbox.mapboxsdk.Mapbox;

public class MapUtils {
    public interface OnConfirmClick {
        void onConfirm(boolean arg1);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnConfirmClick mapUtils$OnConfirmClick0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, OnConfirmClick mapUtils$OnConfirmClick0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnConfirmClick mapUtils$OnConfirmClick0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static boolean aya() {
    }

    public static void dN(boolean z) {
        Mapbox.setConnected(Boolean.valueOf((PrivacyAuthManager.getInstance().aQF()) && (z)));
        PreferencesUtil.Wwwwwwwwwwwwwwwwwww("pref_key_silent_map", z);
    }

    public static void lambda$h9qZ9MZyjYEMH1-7W7d-eqroFKQ(OnConfirmClick mapUtils$OnConfirmClick0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$kTeEDvlwq9-kb3pwaY-fhYJRmtg(OnConfirmClick mapUtils$OnConfirmClick0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static MapkitOptions no(int v) {
        Builder mapkitOptions$Builder0 = new Builder();
        Mapkit.yg(v);
        mapkitOptions$Builder0.yj(v);
        int v1 = 3;
        if(ServiceConfig.isLDMEnabled()) {
            mapkitOptions$Builder0.yk(3);
            return mapkitOptions$Builder0.bSh();
        }
        int v2 = 0;
        int v3 = PreferencesUtil.getInt("pref_key_map_switch", 0);
        if(v3 == 0) {
            v2 = CountryUtils.bNj() ^ 1;
        }
        else if(v3 == 2) {
            v2 = 1;
        }
        if(v2 == 0) {
            v1 = 2;
        }
        mapkitOptions$Builder0.yk(v1);
        if(v2 != 0) {
            MapUtils.dN(MapUtils.aya());
        }
        return mapkitOptions$Builder0.bSh();
    }
}

