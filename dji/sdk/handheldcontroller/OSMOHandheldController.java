package dji.sdk.handheldcontroller;

import dji.common.error.DJIError;
import dji.common.handheld.LEDCommand;
import dji.common.handheld.PowerMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.ConnectivityUtil;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class OSMOHandheldController extends HandheldController {
    @Override  // dji.sdk.handheldcontroller.HandheldController
    public void controlLEDWithCommand(LEDCommand lEDCommand0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(KeyHelper.getHandheldControllerKey("LEDCommand"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{lEDCommand0});
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.handheldcontroller.OSMOHandheldController.2 implements DJIGetCallback {
            final CompletionCallbackWith val$callback;

            dji.sdk.handheldcontroller.OSMOHandheldController.2(OSMOHandheldController oSMOHandheldController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.handheldcontroller.HandheldController
    public void getStickGimbalControlEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.handheldcontroller.OSMOHandheldController.5 implements DJIGetCallback {
            final CompletionCallbackWith val$callback;

            dji.sdk.handheldcontroller.OSMOHandheldController.5(OSMOHandheldController oSMOHandheldController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Boolean)dJISDKCacheParamValue0.getData()));
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIError.COMMON_UNDEFINED);
            }
        }

    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
        return ConnectivityUtil.isHandHeldConnected;
    }

    @Override  // dji.sdk.handheldcontroller.HandheldController
    public void setPowerMode(PowerMode powerMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new Builder().Bt("HandheldController").TR(0).Bv("PowerMode").dXB();
        this.cache.setValue(dJISDKCacheKey0, powerMode0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.handheldcontroller.HandheldController
    public void setStickGimbalControlEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.handheldcontroller.OSMOHandheldController.4 implements DJISetCallback {
            final CompletionCallback val$callback;

            dji.sdk.handheldcontroller.OSMOHandheldController.4(CompletionCallback commonCallbacks$CompletionCallback0) {
                OSMOHandheldController.this = oSMOHandheldController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }
}

