package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class AvoidanceStateManager {
    public static class Inner {
        private static AvoidanceStateManager lXs;

        static {
        }

        static AvoidanceStateManager dUS() {
            return Inner.lXs;
        }
    }

    private static String TAG;
    public static String lXq;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AvoidanceStateManager avoidanceStateManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AvoidanceStateManager avoidanceStateManager0) {
        avoidanceStateManager0.dUQ();
    }

    private void dUQ() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.5 implements DJISetCallback {
            final AvoidanceStateManager lXr;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.5() {
                AvoidanceStateManager.this = avoidanceStateManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                DJILog.logWriteI(AvoidanceStateManager.TAG, "sendUpwardAvoidanceCmd: fail," + dJIError0.toString());
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private void dUR() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.6 implements DJISetCallback {
            final AvoidanceStateManager lXr;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.6(AvoidanceStateManager avoidanceStateManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public static AvoidanceStateManager getInstance() {
    }

    public void vP(boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.1 implements DJIGetCallback {
            final AvoidanceStateManager lXr;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.1() {
                AvoidanceStateManager.this = avoidanceStateManager0;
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

    public void vQ(boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.2 implements DJIGetCallback {
            final AvoidanceStateManager lXr;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.2(AvoidanceStateManager avoidanceStateManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void vR(boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.3 implements DJIGetCallback {
            final AvoidanceStateManager lXr;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.3(AvoidanceStateManager avoidanceStateManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void vS(boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.4 implements DJIGetCallback {
            final AvoidanceStateManager lXr;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AvoidanceStateManager.4(AvoidanceStateManager avoidanceStateManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }
}

