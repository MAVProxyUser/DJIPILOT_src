package dji.sdk.basestation;

import dji.common.basestation.BaseStationBatteryState;
import dji.common.basestation.BaseStationState.Callback;
import dji.common.basestation.BaseStationState;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CopyOnWriteArrayList;

public class BaseStation extends BaseComponent implements DJIParamAccessListener {
    private BaseStationState lDd;
    private BaseStationBatteryState lDe;
    private CopyOnWriteArrayList lDf;
    private CopyOnWriteArrayList lDg;
    Runnable lDh;
    Runnable lDi;

    public BaseStation() {
        this.lDf = new CopyOnWriteArrayList();
        this.lDg = new CopyOnWriteArrayList();
        this.lDh = new Runnable() {
            final BaseStation lDj;

            @Override
            public void run() {
            }
        };
        this.lDi = new Runnable() {
            final BaseStation lDj;

            @Override
            public void run() {
                if(this.lDj.lDf != null) {
                    for(Object object0: this.lDj.lDf) {
                        Callback baseStationState$Callback0 = (Callback)object0;
                        if(baseStationState$Callback0 == null) {
                            continue;
                        }
                        baseStationState$Callback0.onUpdateBaseStationState(this.lDj.lDd);
                    }
                }
            }
        };
    }

    public void Wwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.performAction(KeyHelper.getBaseStationKey("ResetBaseStationReferencingLocation"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final BaseStation lDj;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.basestation.BaseStation.5 implements DJISetCallback {
            final BaseStation lDj;
            final CompletionCallback val$callback;

            dji.sdk.basestation.BaseStation.5(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseStation.this = baseStation0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0, Object[] arr_object) {
        CacheHelper.performAction(KeyHelper.getBaseStationKey(s), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final BaseStation lDj;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, arr_object);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.basestation.BaseStation.6 implements DJIGetCallback {
            final BaseStation lDj;
            final CompletionCallbackWith val$callback;

            dji.sdk.basestation.BaseStation.6(BaseStation baseStation0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static BaseStationBatteryState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseStation baseStation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.basestation.BaseStationBatteryState.Callback baseStationBatteryState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback baseStationState$Callback0) {
        if(this.lDf != null && baseStationState$Callback0 != null && (this.lDf.contains(baseStationState$Callback0))) {
            this.lDf.remove(baseStationState$Callback0);
        }
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseStation baseStation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.basestation.BaseStationBatteryState.Callback baseStationBatteryState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback baseStationState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationCoordinate3D0, "BaseStationReferencingLocation", commonCallbacks$CompletionCallback0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public boolean dMX() {
    }

    public void getName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void init(int v) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) {
            if("BaseStationState".equals(dJISDKCacheKey0.dXy())) {
                this.lDd = (BaseStationState)dJISDKCacheParamValue1.getData();
                CallbackThreadMgr.post(this.lDi);
            }
            if("BaseStationBatteryState".equals(dJISDKCacheKey0.dXy())) {
                this.lDe = (BaseStationBatteryState)dJISDKCacheParamValue1.getData();
                CallbackThreadMgr.post(this.lDh);
            }
        }
    }

    public void setName(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

