package dji.sdksharedlib.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJICompletionHelper {
    class DefaultCompletionCallback implements InnerCallback {
        private DJIParamAccessListener listener;
        private InnerCallback mez;
        final DJICompletionHelper mqW;
        private Runnable runnable;

        public DefaultCompletionCallback(DJICompletionHelper dJICompletionHelper0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Runnable runnable0, DJIParamAccessListener dJIParamAccessListener0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {
        }
    }

    private static final String TAG;
    private Handler handler;
    private static DJICompletionHelper mqN;
    private FLYC_STATE mqO;
    private FLYC_STATE mqP;
    private static final int mqQ;
    private static final DJISDKCacheKey mqR;
    private DefaultCompletionCallback mqS;
    final DJIParamAccessListener mqT;
    final Runnable mqU;
    private DefaultCompletionCallback mqV;

    static {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompletionHelper dJICompletionHelper0) {
    }

    static DefaultCompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompletionHelper dJICompletionHelper0) {
    }

    static FLYC_STATE Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompletionHelper dJICompletionHelper0) {
    }

    static FLYC_STATE Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompletionHelper dJICompletionHelper0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
    }

    static FLYC_STATE Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompletionHelper dJICompletionHelper0) {
    }

    static FLYC_STATE Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompletionHelper dJICompletionHelper0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
    }

    public void eR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void eS(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public static DJICompletionHelper getInstance() {
    }

    class dji.sdksharedlib.util.DJICompletionHelper.1 extends Handler {
        final DJICompletionHelper mqW;

        dji.sdksharedlib.util.DJICompletionHelper.1(DJICompletionHelper dJICompletionHelper0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }


    class dji.sdksharedlib.util.DJICompletionHelper.2 implements DJIParamAccessListener {
        final DJICompletionHelper mqW;

        dji.sdksharedlib.util.DJICompletionHelper.2() {
            DJICompletionHelper.this = dJICompletionHelper0;
            super();
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdksharedlib.util.DJICompletionHelper.3 implements Runnable {
        final DJICompletionHelper mqW;

        dji.sdksharedlib.util.DJICompletionHelper.3(DJICompletionHelper dJICompletionHelper0) {
        }

        @Override
        public void run() {
            DJICompletionHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mqW).onFails(DJIError.COMMON_TIMEOUT);
        }
    }

}

