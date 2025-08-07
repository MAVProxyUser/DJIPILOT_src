package com.amap.api.location;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import com.loc.d;
import com.loc.en;
import com.loc.n;

public class AMapLocationClient {
    Context a;
    d b;

    public AMapLocationClient(Context context0) {
        if(context0 == null) {
            throw new IllegalArgumentException("Context参数不能为null");
        }
        try {
            this.a = context0.getApplicationContext();
            this.b = AMapLocationClient.a(this.a, null);
            return;
        }
        catch(Throwable throwable0) {
        }
        en.a(throwable0, "AMapLocationClient", "AMapLocationClient 1");
    }

    public AMapLocationClient(Context context0, Intent intent0) {
    }

    private static d a(Context context0, Intent intent0) {
    }

    public void disableBackgroundLocation(boolean z) {
    }

    public void enableBackgroundLocation(int v, Notification notification0) {
    }

    public static String getDeviceId(Context context0) {
        return n.y(context0);
    }

    public AMapLocation getLastKnownLocation() {
    }

    public String getVersion() {
    }

    public boolean isStarted() {
    }

    public void onDestroy() {
        try {
            if(this.b != null) {
                this.b.d();
                return;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "AMapLocationClient", "onDestroy");
            return;
        }
    }

    public static void setApiKey(String s) {
    }

    public void setLocationListener(AMapLocationListener aMapLocationListener0) {
    }

    public void setLocationOption(AMapLocationClientOption aMapLocationClientOption0) {
    }

    public void startAssistantLocation() {
        try {
            if(this.b != null) {
                this.b.f();
                return;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "AMapLocationClient", "startAssistantLocation");
            return;
        }
    }

    public void startAssistantLocation(WebView webView0) {
    }

    public void startLocation() {
    }

    public void stopAssistantLocation() {
    }

    public void stopLocation() {
    }

    public void unRegisterLocationListener(AMapLocationListener aMapLocationListener0) {
    }
}

