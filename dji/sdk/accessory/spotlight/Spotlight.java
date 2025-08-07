package dji.sdk.accessory.spotlight;

import dji.common.accessory.SpotlightState.Callback;
import dji.common.accessory.SpotlightState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class Spotlight extends BaseComponent {
    private Callback lCi;
    private SpotlightState lCj;
    private DJIParamAccessListener lCk;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.accessory.spotlight.Spotlight.2 implements DJISetCallback {
            final Spotlight lCl;
            final CompletionCallback val$callback;

            dji.sdk.accessory.spotlight.Spotlight.2(Spotlight spotlight0, CompletionCallback commonCallbacks$CompletionCallback0) {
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

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spotlight spotlight0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback spotlightState$Callback0) {
    }

    public SpotlightState dMU() {
    }

    private void dMV() {
    }

    private void dMW() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public static void lambda$yuEOH8tHkwcmkWjpKdERzcXgP2k(Spotlight spotlight0) {
    }

    private void registerListener() {
    }

    public void setEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.accessory.spotlight.Spotlight.1 implements DJISetCallback {
            final Spotlight lCl;
            final CompletionCallback val$callback;

            dji.sdk.accessory.spotlight.Spotlight.1(Spotlight spotlight0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private void unregisterListener() {
        synchronized(this) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lCk);
        }
    }

    class dji.sdk.accessory.spotlight.Spotlight.3 implements DJIParamAccessListener {
        final Spotlight lCl;

        dji.sdk.accessory.spotlight.Spotlight.3(Spotlight spotlight0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

