package dji.internal.callback;

import android.os.Handler;
import android.os.HandlerThread;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class SDKExternalCallbackThreadMgr {
    private static Handler elz;
    private static HandlerThread handlerThread;
    private static boolean jpV;
    private static boolean jpW;
    private static Handler jpX;

    static {
    }

    public static DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {

        final class dji.internal.callback.SDKExternalCallbackThreadMgr.1 implements DJIDataCallBack {
            final CompletionCallback val$callback;

            dji.internal.callback.SDKExternalCallbackThreadMgr.1(CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
        if(commonCallbacks$CompletionCallback0 != null) {
            commonCallbacks$CompletionCallback0.onResult(dJIError0);
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Object object0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Object object0, Object object1) {
        if(commonCallbacks$CompletionCallbackWithTwoParam0 != null) {
            commonCallbacks$CompletionCallbackWithTwoParam0.onSuccess(object0, object1);
        }
    }

    public static DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, Class class0) {

        final class dji.internal.callback.SDKExternalCallbackThreadMgr.2 implements DJIDataCallBack {
            final CompletionCallback val$callback;
            final Class val$clazz;

            dji.internal.callback.SDKExternalCallbackThreadMgr.2(CompletionCallback commonCallbacks$CompletionCallback0, Class class0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Object object0, Object object1) {
    }

    public static void lambda$PlYZ0l8wOmtMomorb2rEcELPf_c(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    public static void lambda$kELiwRoOfD1uvnvfC8O-_jLXhf4(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, DJIError dJIError0) {
    }

    public static void lambda$kEwL4_mpZAgmShGzcBb1FrhReV8(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Object object0) {
    }

    public static void lambda$v_n28uxEoE9MT5WUj8-fkoY-QX8(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Object object0, Object object1) {
    }

    public static void lambda$z5iLiDYuwfubDA9zXnJkhbJoBco(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void pJ(boolean z) {
        SDKExternalCallbackThreadMgr.jpV = z;
    }

    public static void pK(boolean z) {
    }

    public static void post(Runnable runnable0) {
    }
}

