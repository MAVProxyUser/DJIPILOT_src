package dji.sdksharedlib.extension;

import dji.common.error.DJIError;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class RepeatGet implements DJIGetCallback, Runnable {
    public final String TAG;
    private int count;
    private DJISDKCacheKey key;
    private DJIGetCallback lLV;
    private int lLW;
    private int lqG;
    private int lqH;
    private Runnable runnable;

    public RepeatGet(DJISDKCacheKey dJISDKCacheKey0, int v, int v1, DJIGetCallback dJIGetCallback0) {
    }

    public RepeatGet(DJISDKCacheKey dJISDKCacheKey0, int v, DJIGetCallback dJIGetCallback0) {
    }

    public RepeatGet(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
    }

    private void dRd() {

        class dji.sdksharedlib.extension.RepeatGet.1 implements DJIGetCallback {
            final RepeatGet lLX;

            dji.sdksharedlib.extension.RepeatGet.1(RepeatGet repeatGet0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    private void dRe() {

        class dji.sdksharedlib.extension.RepeatGet.2 implements DJIGetCallback {
            final RepeatGet lLX;

            dji.sdksharedlib.extension.RepeatGet.2(RepeatGet repeatGet0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.listener.DJIGetCallback
    public void onFails(DJIError dJIError0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIGetCallback
    public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    @Override
    public void run() {
        this.start();
    }

    public void start() {
    }
}

