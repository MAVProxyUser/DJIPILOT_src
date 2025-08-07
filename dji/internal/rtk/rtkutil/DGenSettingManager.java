package dji.internal.rtk.rtkutil;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.rtk.model.RtcmUserInfo;
import dji.midware.MidWare;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DGenSettingManager {
    private Gson cCN;
    private SharedPreferences jLR;
    private static DGenSettingManager jLS;
    public static final String jLT;
    private static final String jLU;

    public DGenSettingManager() {
        this.cCN = new Gson();
        this.jLR = DjiSharedPreferencesManager.bg(((Context)MidWare.bOJ.get()));
        String s = this.dgk();
        if(!TextUtils.isEmpty(s)) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww("PreRTKUsedSerial_Number", s, null);
        }
    }

    public void HA(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.rtk.rtkutil.DGenSettingManager.1 implements DJIGetCallback {
            final DGenSettingManager jLV;
            final CompletionCallbackWith val$callback;

            dji.internal.rtk.rtkutil.DGenSettingManager.1(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                DGenSettingManager.this = dGenSettingManager0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmUserInfo rtcmUserInfo0) {
    }

    public boolean asX() {
    }

    public boolean bkr() {
    }

    public int dgh() {
    }

    public boolean dgi() {
    }

    public RtcmUserInfo dgj() {
    }

    private String dgk() {
    }

    public static DGenSettingManager getInstance() {
        DGenSettingManager dGenSettingManager0;
        Class class0 = DGenSettingManager.class;
        synchronized(class0) {
            if(DGenSettingManager.jLS == null) {
                DGenSettingManager.jLS = new DGenSettingManager();
            }
            dGenSettingManager0 = DGenSettingManager.jLS;
        }
        return dGenSettingManager0;
    }

    public void wJ(String s) {
    }
}

