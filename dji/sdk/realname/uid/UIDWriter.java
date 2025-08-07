package dji.sdk.realname.uid;

import dji.common.error.DJIError;
import dji.common.realname.AppActivationState.AppActivationStateListener;
import dji.common.realname.AppActivationState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.util.Util;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.util.DJISDKCacheThreadManager;
import dji.thirdparty.rx.Subscription;
import java.util.List;

public class UIDWriter {
    static class SingletonHolder {
        private static final UIDWriter lKV;

        static {
        }

        static UIDWriter dQD() {
        }
    }

    private static final String TAG;
    private Subscription jAa;
    private AppActivationState lKL;
    private String lKM;
    private UIDState lKN;
    private Boolean lKO;
    private boolean lKP;
    private boolean lKQ;
    private DJIParamAccessListener lKR;
    private OnUIDStateChangeListener lKS;
    private OnKeyUIDChangeListener lKT;
    private DJIParamAccessListener lKj;
    private final List listeners;

    private UIDWriter() {
    }

    UIDWriter(dji.sdk.realname.uid.UIDWriter.1 uIDWriter$10) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(KeyHelper.getFlightControllerKey("RealNameSystemUID"), s, Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationStateListener appActivationState$AppActivationStateListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, Long long0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationStateListener appActivationState$AppActivationStateListener0) {
        return this.listeners.remove(appActivationState$AppActivationStateListener0);
    }

    static UIDState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0, UIDState uIDState0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0, Boolean boolean0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0, String s) {
        uIDWriter0.lKM = s;
        return s;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDWriter uIDWriter0, Runnable runnable0, long v) {
        uIDWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(runnable0, v);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationStateListener appActivationState$AppActivationStateListener0) {
    }

    private void dQA() {
        synchronized(this) {
            AppActivationState appActivationState0 = this.lKL;
            if(this.lKO == null) {
                appActivationState0 = AppActivationState.UNKNOWN;
            }
            else if(!this.lKO.booleanValue()) {
                appActivationState0 = AppActivationState.NOT_SUPPORTED;
            }
            else if(this.lKP) {
                appActivationState0 = AppActivationState.ACTIVATED;
            }
            else if(this.lKN == UIDState.IN_CHINA_NOT_LOGGED_IN) {
                appActivationState0 = AppActivationState.LOGIN_REQUIRED;
            }
            if(appActivationState0 != this.lKL) {
                this.lKL = appActivationState0;
                if(!this.listeners.isEmpty()) {
                    for(Object object0: this.listeners) {
                        AppActivationStateListener appActivationState$AppActivationStateListener0 = (AppActivationStateListener)object0;
                        if(appActivationState$AppActivationStateListener0 == null) {
                            continue;
                        }
                        DJISDKCacheThreadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UIDWriter.lN1CdEzeDnuwx1ufiwJIDX7_ruI(this, appActivationState$AppActivationStateListener0), false);
                    }
                }
            }
        }
    }

    private void dQB() {
    }

    private void dQw() {
    }

    private void dQx() {
    }

    private boolean dQy() {
    }

    private void dQz() {

        class dji.sdk.realname.uid.UIDWriter.4 implements CompletionCallback {
            final UIDWriter lKU;

            dji.sdk.realname.uid.UIDWriter.4(UIDWriter uIDWriter0) {
            }

            private void dQC() {
            }

            public static void lambda$IHj2GsodGDSRtGrd33ZiRTj0dLw(dji.sdk.realname.uid.UIDWriter.4 uIDWriter$40) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 == DJIError.COMMON_TIMEOUT) {
                    -..Lambda.UIDWriter.4.IHj2GsodGDSRtGrd33ZiRTj0dLw -$$Lambda$UIDWriter$4$IHj2GsodGDSRtGrd33ZiRTj0dLw0 = new -..Lambda.UIDWriter.4.IHj2GsodGDSRtGrd33ZiRTj0dLw(this);
                    UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU, -$$Lambda$UIDWriter$4$IHj2GsodGDSRtGrd33ZiRTj0dLw0, 1L);
                }
            }
        }

    }

    public void destroy() {
    }

    private void enableRealNameSystem(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.realname.uid.UIDWriter.5 implements DJIActionCallback {
            final UIDWriter lKU;
            final CompletionCallback val$callback;

            dji.sdk.realname.uid.UIDWriter.5(CompletionCallback commonCallbacks$CompletionCallback0) {
                UIDWriter.this = uIDWriter0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public AppActivationState getAppActivationState() {
        return this.lKL;
    }

    public static UIDWriter getInstance() {
    }

    public void init() {
    }

    public static void lambda$fJgtEA1wGe8zT3osUOUwMveIMC4(Runnable runnable0, Long long0) {
    }

    public static void lambda$lN1CdEzeDnuwx1ufiwJIDX7_ruI(UIDWriter uIDWriter0, AppActivationStateListener appActivationState$AppActivationStateListener0) {
        uIDWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appActivationState$AppActivationStateListener0);
    }

    public void lambda$new$0$UIDWriter(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void removeAllListeners() {
        if(!this.listeners.isEmpty()) {
            this.listeners.clear();
        }
    }

    private void stopTimer() {
        synchronized(this) {
            if(this.jAa != null && !this.jAa.isUnsubscribed()) {
                this.jAa.unsubscribe();
            }
        }
    }

    class dji.sdk.realname.uid.UIDWriter.1 implements DJIParamAccessListener {
        final UIDWriter lKU;

        dji.sdk.realname.uid.UIDWriter.1(UIDWriter uIDWriter0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            int v;
            if(dJISDKCacheParamValue1 == null) {
                UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU, null);
                v = 0;
            }
            else {
                UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU, ((Boolean)dJISDKCacheParamValue1.getData()));
                if(UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU) != null && (UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU).booleanValue())) {
                    v = 1;
                    UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU);
                    UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU);
                }
                else {
                    v = 0;
                }
            }
            if(v == 0) {
                UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU);
            }
            UIDWriter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKU);
        }
    }


    class dji.sdk.realname.uid.UIDWriter.2 implements OnUIDStateChangeListener {
        final UIDWriter lKU;

        dji.sdk.realname.uid.UIDWriter.2(UIDWriter uIDWriter0) {
        }

        @Override  // dji.sdk.realname.uid.UIDProvider$OnUIDStateChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDState uIDState0) {
        }
    }


    class dji.sdk.realname.uid.UIDWriter.3 implements OnKeyUIDChangeListener {
        final UIDWriter lKU;

        dji.sdk.realname.uid.UIDWriter.3(UIDWriter uIDWriter0) {
        }

        @Override  // dji.sdk.realname.uid.UIDProvider$OnKeyUIDChangeListener
        public void onUpdate(String s) {
        }
    }

}

