package dji.sdk.flightcontroller;

import dji.common.error.DJIError;
import dji.common.flightcontroller.RTKState.Callback;
import dji.common.flightcontroller.RTKState;
import dji.common.flightcontroller.rtk.RTKBaseStationInformation;
import dji.common.flightcontroller.rtk.RTKConnectionStateWithBaseStationReferenceSource;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CopyOnWriteArrayList;

public class RTK implements DJIParamAccessListener {
    public interface RTKBaseStationListCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKBaseStationInformation[] arg1);
    }

    public interface RTKConnectionStateWithBaseStationReferenceSourceCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKConnectionStateWithBaseStationReferenceSource arg1, RTKBaseStationInformation arg2);
    }

    private Callback lFA;
    private RTKBaseStationListCallback lFB;
    private RTKConnectionStateWithBaseStationReferenceSourceCallback lFC;
    private CopyOnWriteArrayList lFD;
    Runnable lFE;
    Runnable lFF;
    Runnable lFG;
    Runnable lFH;
    private RTKState lFv;
    private ReferenceStationSource lFw;
    private RTKBaseStationInformation[] lFx;
    private RTKBaseStationInformation lFy;
    private RTKConnectionStateWithBaseStationReferenceSource lFz;

    public void Wwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RTKEnabled", commonCallbacks$CompletionCallbackWith0);
    }

    static RTKBaseStationInformation Wwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
    }

    static RTKConnectionStateWithBaseStationReferenceSource Wwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
    }

    static RTKConnectionStateWithBaseStationReferenceSourceCallback Wwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
        return rTK0.lFC;
    }

    static RTKBaseStationInformation[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static RTKBaseStationListCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
    }

    static RTKState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
        return rTK0.lFv;
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
        return rTK0.lFA;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.setValue(KeyHelper.getRTKKey(s), object0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final RTK lFI;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.flightcontroller.RTK.7 implements DJIGetCallback {
            final RTK lFI;
            final CompletionCallbackWith val$callback;

            dji.sdk.flightcontroller.RTK.7(RTK rTK0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    static ReferenceStationSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0, Object[] arr_object) {
        CacheHelper.performAction(KeyHelper.getRTKKey(s), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final RTK lFI;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, arr_object);
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.flightcontroller.rtk.ReferenceStationSource.Callback referenceStationSource$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback rTKState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.flightcontroller.rtk.ReferenceStationSource.Callback referenceStationSource$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKBaseStationListCallback rTK$RTKBaseStationListCallback0) {
        this.lFB = rTK$RTKBaseStationListCallback0;
        if(rTK$RTKBaseStationListCallback0 != null) {
            RTKBaseStationInformation[] arr_rTKBaseStationInformation = this.lFx;
            if(arr_rTKBaseStationInformation != null) {
                rTK$RTKBaseStationListCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_rTKBaseStationInformation);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKConnectionStateWithBaseStationReferenceSourceCallback rTK$RTKConnectionStateWithBaseStationReferenceSourceCallback0) {
    }

    public void destroy() {
    }

    public boolean isConnected() {
        return ((Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getRTKKey("IsRTKConnected"), Boolean.valueOf(false))).booleanValue();
    }

    public boolean isRTKHealthy() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdk.flightcontroller.RTK.1 implements Runnable {
        final RTK lFI;

        dji.sdk.flightcontroller.RTK.1() {
            RTK.this = rTK0;
            super();
        }

        @Override
        public void run() {
            if(RTK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK.this) != null && RTK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK.this) != null) {
                for(Object object0: RTK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK.this)) {
                    dji.common.flightcontroller.rtk.ReferenceStationSource.Callback referenceStationSource$Callback0 = (dji.common.flightcontroller.rtk.ReferenceStationSource.Callback)object0;
                    if(referenceStationSource$Callback0 == null) {
                        continue;
                    }
                    referenceStationSource$Callback0.onReferenceStationSourceUpdate(RTK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK.this));
                }
            }
        }
    }


    class dji.sdk.flightcontroller.RTK.2 implements Runnable {
        final RTK lFI;

        dji.sdk.flightcontroller.RTK.2() {
            RTK.this = rTK0;
            super();
        }

        @Override
        public void run() {
        }
    }


    class dji.sdk.flightcontroller.RTK.3 implements Runnable {
        final RTK lFI;

        dji.sdk.flightcontroller.RTK.3() {
            RTK.this = rTK0;
            super();
        }

        @Override
        public void run() {
        }
    }


    class dji.sdk.flightcontroller.RTK.4 implements Runnable {
        final RTK lFI;

        dji.sdk.flightcontroller.RTK.4(RTK rTK0) {
        }

        @Override
        public void run() {
        }
    }

}

