package dji.internal.callback;

import dji.common.error.DJIError;
import dji.common.error.DJIWaypointV2Error;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.analytics.listener.DJIAnalyticsEventListener;
import dji.internal.network.DJIAnalyticsEvent;
import dji.keysdk.callback.KeyListener;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.sdk.DJISDKInnerInitEvent;
import dji.sdk.accessory.speaker.TransmissionListener;
import dji.sdk.base.BaseComponent;
import dji.sdk.base.BaseProduct.ComponentKey;
import dji.sdk.base.BaseProduct;
import dji.sdk.media.DownloadListener;
import dji.sdk.sdkmanager.DJISDKManager.SDKManagerCallback;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallback;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWith;
import dji.waypointv2.natives.util.NativeCallbackUtils.CommonCallbackWithTwoParam;
import java.util.List;

public class CallbackThreadMgr {
    public static CommonCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {

        final class dji.internal.callback.CallbackThreadMgr.19 implements CommonCallback {
            final CompletionCallback val$callback;

            dji.internal.callback.CallbackThreadMgr.19(CompletionCallback commonCallbacks$CompletionCallback0) {
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallback
            public void onFailure(int v) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallback
            public void onSuccess() {
            }
        }

    }

    public static DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        return SDKExternalCallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
    }

    public static CommonCallbackWith Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        final class dji.internal.callback.CallbackThreadMgr.20 implements CommonCallbackWith {
            final CompletionCallbackWith val$callback;

            dji.internal.callback.CallbackThreadMgr.20(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onFailure(int v) {
                DJIWaypointV2Error dJIWaypointV2Error0 = DJIWaypointV2Error.getDJIError(v);
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIWaypointV2Error0);
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransmissionListener transmissionListener0, int v) {

        final class dji.internal.callback.CallbackThreadMgr.9 implements Runnable {
            final TransmissionListener jpz;
            final int val$index;

            dji.internal.callback.CallbackThreadMgr.9(TransmissionListener transmissionListener0, int v) {
            }

            @Override
            public void run() {
                this.jpz.lg(this.val$index);
            }
        }

    }

    public static DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, Class class0) {
    }

    public static CommonCallbackWithTwoParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {

        final class dji.internal.callback.CallbackThreadMgr.21 implements CommonCallbackWithTwoParam {
            final CompletionCallbackWithTwoParam jpQ;

            dji.internal.callback.CallbackThreadMgr.21(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWithTwoParam
            public void onFailure(int v) {
            }

            @Override  // dji.waypointv2.natives.util.NativeCallbackUtils$CommonCallbackWithTwoParam
            public void onSuccess(Object object0, Object object1) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpQ, object0, object1);
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Object object0) {
        SDKExternalCallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, object0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, DJIError dJIError0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Object object0, Object object1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsEventListener dJIAnalyticsEventListener0, String s, String s1, DJIAnalyticsEvent dJIAnalyticsEvent0) {

        final class dji.internal.callback.CallbackThreadMgr.17 implements Runnable {
            final DJIAnalyticsEventListener jpK;
            final String jpL;
            final String jpM;
            final DJIAnalyticsEvent jpN;

            dji.internal.callback.CallbackThreadMgr.17(DJIAnalyticsEventListener dJIAnalyticsEventListener0, String s, String s1, DJIAnalyticsEvent dJIAnalyticsEvent0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsEventListener dJIAnalyticsEventListener0, List list0, String s) {

        final class dji.internal.callback.CallbackThreadMgr.18 implements Runnable {
            final DJIAnalyticsEventListener jpK;
            final List jpO;
            final String jpP;

            dji.internal.callback.CallbackThreadMgr.18(DJIAnalyticsEventListener dJIAnalyticsEventListener0, List list0, String s) {
                this.jpK = dJIAnalyticsEventListener0;
                this.jpO = list0;
                this.jpP = s;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyListener keyListener0, Object object0, Object object1) {

        final class dji.internal.callback.CallbackThreadMgr.8 implements Runnable {
            final KeyListener jpS;
            final Object jpT;
            final Object jpU;

            dji.internal.callback.CallbackThreadMgr.8(KeyListener keyListener0, Object object0, Object object1) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransmissionListener transmissionListener0) {

        final class dji.internal.callback.CallbackThreadMgr.6 implements Runnable {
            final TransmissionListener jpz;

            dji.internal.callback.CallbackThreadMgr.6(TransmissionListener transmissionListener0) {
            }

            @Override
            public void run() {
                this.jpz.onStart();
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransmissionListener transmissionListener0, int v) {

        final class dji.internal.callback.CallbackThreadMgr.7 implements Runnable {
            final int cQu;
            final TransmissionListener jpz;

            dji.internal.callback.CallbackThreadMgr.7(TransmissionListener transmissionListener0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransmissionListener transmissionListener0, DJIError dJIError0) {

        final class dji.internal.callback.CallbackThreadMgr.10 implements Runnable {
            final TransmissionListener jpz;
            final DJIError val$error;

            dji.internal.callback.CallbackThreadMgr.10(TransmissionListener transmissionListener0, DJIError dJIError0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0) {

        final class dji.internal.callback.CallbackThreadMgr.2 implements Runnable {
            final DownloadListener jpx;

            dji.internal.callback.CallbackThreadMgr.2(DownloadListener downloadListener0) {
                this.jpx = downloadListener0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, long v, long v1) {

        final class dji.internal.callback.CallbackThreadMgr.4 implements Runnable {
            final long jpF;
            final long jpG;
            final DownloadListener jpx;

            dji.internal.callback.CallbackThreadMgr.4(DownloadListener downloadListener0, long v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, long v, long v1, long v2) {

        final class dji.internal.callback.CallbackThreadMgr.3 implements Runnable {
            final long jpF;
            final long jpG;
            final long jpR;
            final DownloadListener jpx;

            dji.internal.callback.CallbackThreadMgr.3(DownloadListener downloadListener0, long v, long v1, long v2) {
                this.jpx = downloadListener0;
                this.jpG = v;
                this.jpF = v1;
                this.jpR = v2;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, DJIError dJIError0) {

        final class dji.internal.callback.CallbackThreadMgr.5 implements Runnable {
            final DownloadListener jpx;
            final DJIError val$error;

            dji.internal.callback.CallbackThreadMgr.5(DownloadListener downloadListener0, DJIError dJIError0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, Object object0) {

        final class dji.internal.callback.CallbackThreadMgr.1 implements Runnable {
            final DownloadListener jpx;
            final Object jpy;

            dji.internal.callback.CallbackThreadMgr.1(DownloadListener downloadListener0, Object object0) {
                this.jpx = downloadListener0;
                this.jpy = object0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKManagerCallback dJISDKManager$SDKManagerCallback0) {

        final class dji.internal.callback.CallbackThreadMgr.15 implements Runnable {
            final SDKManagerCallback jpE;

            dji.internal.callback.CallbackThreadMgr.15(SDKManagerCallback dJISDKManager$SDKManagerCallback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKManagerCallback dJISDKManager$SDKManagerCallback0, long v, long v1) {

        final class dji.internal.callback.CallbackThreadMgr.13 implements Runnable {
            final SDKManagerCallback jpE;
            final long jpF;
            final long jpG;

            dji.internal.callback.CallbackThreadMgr.13(SDKManagerCallback dJISDKManager$SDKManagerCallback0, long v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKManagerCallback dJISDKManager$SDKManagerCallback0, DJIError dJIError0) {

        final class dji.internal.callback.CallbackThreadMgr.12 implements Runnable {
            final SDKManagerCallback jpE;
            final DJIError val$error;

            dji.internal.callback.CallbackThreadMgr.12(SDKManagerCallback dJISDKManager$SDKManagerCallback0, DJIError dJIError0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKManagerCallback dJISDKManager$SDKManagerCallback0, DJISDKInnerInitEvent dJISDKInnerInitEvent0, int v) {

        final class dji.internal.callback.CallbackThreadMgr.16 implements Runnable {
            final SDKManagerCallback jpE;
            final DJISDKInnerInitEvent jpI;
            final int jpJ;

            dji.internal.callback.CallbackThreadMgr.16(SDKManagerCallback dJISDKManager$SDKManagerCallback0, DJISDKInnerInitEvent dJISDKInnerInitEvent0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKManagerCallback dJISDKManager$SDKManagerCallback0, ComponentKey baseProduct$ComponentKey0, BaseComponent baseComponent0, BaseComponent baseComponent1) {
        CallbackThreadMgr.post(new Runnable(dJISDKManager$SDKManagerCallback0, baseProduct$ComponentKey0, baseComponent0, baseComponent1) {
            final SDKManagerCallback jpA;
            final ComponentKey jpB;
            final BaseComponent jpC;
            final BaseComponent jpD;

            @Override
            public void run() {
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKManagerCallback dJISDKManager$SDKManagerCallback0, BaseProduct baseProduct0) {
        if(dJISDKManager$SDKManagerCallback0 == null) {
            return;
        }
        CallbackThreadMgr.post(new Runnable(dJISDKManager$SDKManagerCallback0, baseProduct0) {
            final SDKManagerCallback jpE;
            final BaseProduct jpH;

            {
                this.jpE = dJISDKManager$SDKManagerCallback0;
                this.jpH = baseProduct0;
                super();
            }

            @Override
            public void run() {
            }
        });
    }

    public static void pJ(boolean z) {
    }

    public static void pK(boolean z) {
    }

    public static void post(Runnable runnable0) {
        SDKExternalCallbackThreadMgr.post(runnable0);
    }
}

