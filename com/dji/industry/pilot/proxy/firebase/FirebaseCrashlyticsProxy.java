package com.dji.industry.pilot.proxy.firebase;

import dji.log.DJILog;
import dji.log.DJILogUtils;
import java.lang.reflect.Method;

public class FirebaseCrashlyticsProxy {
    static class Holder {
        private static final FirebaseCrashlyticsProxy gnA;

        static {
        }

        static FirebaseCrashlyticsProxy bCJ() {
        }
    }

    private static final String TAG;
    private Method gnv;
    private Object gny;
    private Method gnz;

    private FirebaseCrashlyticsProxy() {
    }

    FirebaseCrashlyticsProxy(com.dji.industry.pilot.proxy.firebase.FirebaseCrashlyticsProxy.1 firebaseCrashlyticsProxy$10) {
    }

    private void bCH() {
    }

    public static FirebaseCrashlyticsProxy getInstance() {
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.bCH();
        Object object0 = this.gny;
        if(object0 != null) {
            Method method0 = this.gnz;
            if(method0 != null) {
                try {
                    method0.invoke(object0, Boolean.valueOf(z));
                    DJILog.d("FirebaseCrashlyticsProxy", "setCrashlyticsCollectionEnabled: enabled = " + z, new Object[0]);
                }
                catch(Exception exception0) {
                    DJILog.logWriteW("FirebaseCrashlyticsProxy", "setCrashlyticsCollectionEnabled: " + DJILogUtils.exceptionToString(exception0));
                }
                return;
            }
        }
    }

    class com.dji.industry.pilot.proxy.firebase.FirebaseCrashlyticsProxy.1 {
    }

}

