package dji.sdksharedlib.extension;

import android.os.Handler;
import android.os.Message;
import dji.common.error.DJIError;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.lang.ref.WeakReference;

public class TrackKeyModel implements DJIParamAccessListener {
    static final class StaticHandler extends Handler {
        private final WeakReference mOutCls;

        private StaticHandler(TrackKeyModel trackKeyModel0) {
        }

        StaticHandler(TrackKeyModel trackKeyModel0, dji.sdksharedlib.extension.TrackKeyModel.1 trackKeyModel$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private volatile boolean lLN;
    public static final long lLY;
    public static final long lLZ;
    private static final int lMa;
    private final int lMb;
    private final int lMc;
    private final int lMd;
    private final DJISDKCacheKey lMe;
    private final DJIParamAccessListener lMf;
    private long lMg;
    private final StaticHandler lMh;
    private int lMi;
    private int lMj;

    public TrackKeyModel(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
        this.lMb = 0;
        this.lMc = 1;
        this.lMd = 2;
        this.lMg = 200L;
        this.lMi = 0;
        this.lMj = 1;
        this.lLN = false;
        this.lMe = dJISDKCacheKey0;
        this.lMf = dJIParamAccessListener0;
        this.lMh = new StaticHandler(this, null);
    }

    private void SZ(int v) {
    }

    private void Wwwwwwwwwwwwww(boolean z, int v) {

        class dji.sdksharedlib.extension.TrackKeyModel.2 implements Runnable {
            final int lMk;
            final TrackKeyModel lMl;

            dji.sdksharedlib.extension.TrackKeyModel.2(TrackKeyModel trackKeyModel0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {

        class dji.sdksharedlib.extension.TrackKeyModel.1 implements DJISetCallback {
            final int lMk;
            final TrackKeyModel lMl;

            dji.sdksharedlib.extension.TrackKeyModel.1(TrackKeyModel trackKeyModel0, int v) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                TrackKeyModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lMl, false, this.lMk);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackKeyModel trackKeyModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackKeyModel trackKeyModel0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackKeyModel trackKeyModel0, boolean z, int v) {
    }

    public TrackKeyModel aC(long v) {
    }

    public void bindData() {
    }

    public void dRa() {
    }

    public boolean dRf() {
    }

    private void dRg() {
    }

    public void fk(Object object0) {
    }

    public Object getValue() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if((this.dRf()) && (this.lMe.equals(dJISDKCacheKey0))) {
            this.lMf.onValueChange(dJISDKCacheKey0, dJISDKCacheParamValue0, dJISDKCacheParamValue1);
        }
    }

    public void startTracking() {
    }
}

