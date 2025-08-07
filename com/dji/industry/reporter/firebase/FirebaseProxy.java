package com.dji.industry.reporter.firebase;

import android.content.Context;
import android.os.Bundle;
import com.dji.industry.reporter.ReporterInjectManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import dji.log.DJILog;
import dji.log.DJILogUtils;
import java.lang.reflect.Method;
import java.util.HashMap;

public class FirebaseProxy {
    static class Holder {
        private static final FirebaseProxy gRs;

        static {
        }

        static FirebaseProxy bRf() {
            return Holder.gRs;
        }
    }

    private static final String TAG;
    private Object gRo;
    private Method gRp;
    private Method gRq;
    private Method gRr;
    private Method gnv;

    private FirebaseProxy() {
        try {
            this.gnv = FirebaseAnalytics.class.getDeclaredMethod("getInstance", Context.class);
            this.bCH();
            this.gRp = FirebaseAnalytics.class.getDeclaredMethod("logEvent", String.class, Bundle.class);
            this.gRq = FirebaseAnalytics.class.getDeclaredMethod("setUserProperty", String.class, String.class);
            this.gRr = FirebaseAnalytics.class.getDeclaredMethod("setAnalyticsCollectionEnabled", Boolean.TYPE);
        }
        catch(Exception exception0) {
            DJILog.logWriteW("FirebaseProxy", "FirebaseProxy: " + DJILogUtils.exceptionToString(exception0));
        }
        this.setUserProperty("build_type", ReporterInjectManager.INSTANCE.getReporterInject().aOs());
    }

    FirebaseProxy(com.dji.industry.reporter.firebase.FirebaseProxy.1 firebaseProxy$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0) {
    }

    private void bCH() {
    }

    public static FirebaseProxy getInstance() {
    }

    private boolean mH(String s) {
    }

    public void setAnalyticsCollectionEnabled(boolean z) {
    }

    public void setUserProperty(String s, String s1) {
    }

    class com.dji.industry.reporter.firebase.FirebaseProxy.1 {
    }

}

