package dji.internal.util;

import android.content.res.Resources;
import dji.common.error.DJIError;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.base.BaseProduct;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.io.File;
import java.util.concurrent.CountDownLatch;

public class Util {
    public static float calcAbsoluteAngle(float f, float f1) {
    }

    public static void cdlAwait(CountDownLatch countDownLatch0, int v) {
    }

    public static void cdlCountDown(CountDownLatch countDownLatch0) {
    }

    public static void cdlReset(CountDownLatch countDownLatch0, int v) {
    }

    public static boolean checkProductConnection(CompletionCallback commonCallbacks$CompletionCallback0, Model[] arr_model) {
        BaseProduct baseProduct0 = DJISDKManager.getInstance().getProduct();
        if(baseProduct0 != null && baseProduct0.getModel() != null) {
            for(int v = 0; v < arr_model.length; ++v) {
                Model model0 = arr_model[v];
                if(baseProduct0.getModel().equals(model0)) {
                    return true;
                }
            }
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
            return false;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_DISCONNECTED);
        return false;
    }

    public static boolean checkProductConnection(Model[] arr_model, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public static DJIActionCallback getDefaultActionCallback(CompletionCallback commonCallbacks$CompletionCallback0) {
        return new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        };
    }

    public static DJIGetCallback getDefaultGetCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        final class dji.internal.util.Util.2 implements DJIGetCallback {
            final CompletionCallbackWith val$callback;

            dji.internal.util.Util.2(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public static DJISetCallback getDefaultSetCallback(CompletionCallback commonCallbacks$CompletionCallback0) {

        final class dji.internal.util.Util.1 implements DJISetCallback {
            final CompletionCallback val$callback;

            dji.internal.util.Util.1(CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public static long getDirSize(File file0) {
    }

    public static Resources getResouce() {
    }

    public static String getString(String s) {
    }

    public static void getValue(DJISDKCacheKey dJISDKCacheKey0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public static void performAction(DJISDKCacheKey dJISDKCacheKey0, CompletionCallback commonCallbacks$CompletionCallback0, Object[] arr_object) {
        DJISDKCache.getInstance().performAction(dJISDKCacheKey0, Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), arr_object);
    }

    public static void setValue(DJISDKCacheKey dJISDKCacheKey0, CompletionCallback commonCallbacks$CompletionCallback0, Object object0) {
    }
}

