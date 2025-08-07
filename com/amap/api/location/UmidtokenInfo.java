package com.amap.api.location;

import android.content.Context;
import android.os.Handler;
import com.loc.en;

public class UmidtokenInfo {
    static final class a implements AMapLocationListener {
        @Override  // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation0) {
            try {
                if(UmidtokenInfo.a() != null) {
                    UmidtokenInfo.a.removeCallbacksAndMessages(null);
                    UmidtokenInfo.a().onDestroy();
                    return;
                }
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "UmidListener", "onLocationChanged");
                return;
            }
        }
    }

    static Handler a;
    static String b;
    static boolean c;
    private static AMapLocationClient d;
    private static long e;

    static {
    }

    static AMapLocationClient a() {
    }

    public static String getUmidtoken() {
    }

    public static void setLocAble(boolean z) {
    }

    public static void setUmidtoken(Context context0, String s) {

        final class com.amap.api.location.UmidtokenInfo.1 implements Runnable {
            com.amap.api.location.UmidtokenInfo.1() {
                super();
            }

            @Override
            public final void run() {
            }
        }

    }
}

