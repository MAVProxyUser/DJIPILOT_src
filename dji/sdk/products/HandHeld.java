package dji.sdk.products;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.base.BaseProduct;
import dji.sdk.handheldcontroller.HandheldController;
import dji.sdk.sdkmanager.DJISDKManager.SDKManagerCallback;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class HandHeld extends BaseProduct {
    private static String COMPONENT;
    private static int COMPONENT_INDEX;
    private DJISDKCache cache;

    static {
    }

    public HandHeld(SDKManagerCallback dJISDKManager$SDKManagerCallback0) {
    }

    public HandheldController getHandHeldController() {
    }

    @Override  // dji.sdk.base.BaseProduct
    public void getName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.products.HandHeld.2 implements DJIGetCallback {
            final CompletionCallbackWith val$callback;

            dji.sdk.products.HandHeld.2(HandHeld handHeld0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((String)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.base.BaseProduct
    public void setName(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.products.HandHeld.1 implements DJISetCallback {
            final CompletionCallback val$callback;

            dji.sdk.products.HandHeld.1(HandHeld handHeld0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }
}

