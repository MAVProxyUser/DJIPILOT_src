package dji.sdk.mobilenetwork;

import dji.common.error.DJIError;
import dji.common.mobilenetwork.MobileNetworkConnectionState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;

public class MobileNetworkLink {
    public interface MobileNetworkLinkListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkConnectionState arg1);
    }

    private int lIJ;
    private MobileNetworkConnectionState lIK;
    private List lIL;
    private Runnable lIM;
    private DJIParamAccessListener lIN;

    public MobileNetworkLink(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mobilenetwork.MobileNetworkLink.3 implements DJISetCallback {
            final MobileNetworkLink lIO;
            final CompletionCallback val$callback;

            dji.sdk.mobilenetwork.MobileNetworkLink.3(MobileNetworkLink mobileNetworkLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink mobileNetworkLink0) {
    }

    static MobileNetworkConnectionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink mobileNetworkLink0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkListener mobileNetworkLink$MobileNetworkLinkListener0) {
        if(this.lIL != null && mobileNetworkLink$MobileNetworkLinkListener0 != null && (this.lIL.contains(mobileNetworkLink$MobileNetworkLinkListener0))) {
            this.lIL.remove(mobileNetworkLink$MobileNetworkLinkListener0);
        }
    }

    static MobileNetworkConnectionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink mobileNetworkLink0, MobileNetworkConnectionState mobileNetworkConnectionState0) {
        mobileNetworkLink0.lIK = mobileNetworkConnectionState0;
        return mobileNetworkConnectionState0;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink mobileNetworkLink0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkListener mobileNetworkLink$MobileNetworkLinkListener0) {
    }

    public MobileNetworkConnectionState dPo() {
    }

    public void destroy() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    private void init() {
    }

    @Override
    public String toString() {
    }

    class dji.sdk.mobilenetwork.MobileNetworkLink.1 implements Runnable {
        final MobileNetworkLink lIO;

        dji.sdk.mobilenetwork.MobileNetworkLink.1() {
            MobileNetworkLink.this = mobileNetworkLink0;
            super();
        }

        @Override
        public void run() {
            if(MobileNetworkLink.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink.this) != null) {
                for(Object object0: MobileNetworkLink.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink.this)) {
                    MobileNetworkLinkListener mobileNetworkLink$MobileNetworkLinkListener0 = (MobileNetworkLinkListener)object0;
                    if(mobileNetworkLink$MobileNetworkLinkListener0 == null) {
                        continue;
                    }
                    mobileNetworkLink$MobileNetworkLinkListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLink.this));
                }
            }
        }
    }


    class dji.sdk.mobilenetwork.MobileNetworkLink.2 implements DJIParamAccessListener {
        final MobileNetworkLink lIO;

        dji.sdk.mobilenetwork.MobileNetworkLink.2(MobileNetworkLink mobileNetworkLink0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

