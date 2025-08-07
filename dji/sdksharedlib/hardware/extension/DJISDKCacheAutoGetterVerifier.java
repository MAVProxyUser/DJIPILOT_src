package dji.sdksharedlib.hardware.extension;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.AbstractionChangeEvent;
import dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJISDKCacheListenerLayer.OnChangeListener;
import dji.sdksharedlib.listener.DJISDKCacheListenerLayer;
import dji.sdksharedlib.util.DJISDKCacheThreadManager;
import java.util.concurrent.ConcurrentHashMap;

public class DJISDKCacheAutoGetterVerifier {
    class AutoGetterHandler extends Handler {
        final DJISDKCacheAutoGetterVerifier meN;

        public AutoGetterHandler(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public class Signal implements Runnable {
        private int interval;
        private DJISDKCacheKey lNr;
        final DJISDKCacheAutoGetterVerifier meN;

        public Signal(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0, DJISDKCacheKey dJISDKCacheKey0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getInterval() {
            return this.interval;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public void run() {
        }

        public void setInterval(int v) {
        }
    }

    private static final int ONE_SECOND;
    private static final String TAG;
    private DJISDKCacheListenerLayer listenerLayer;
    private DJISDKCacheHWAbstractionLayer meE;
    private OnChangeListener meF;
    private ConcurrentHashMap meG;
    private DJISDKCacheCenterTimer meH;
    private AutoGetterHandler meI;
    private static final int meJ;
    private static final int meK;
    private static final int meL;
    private static final int meM;

    public int TH(int v) {
        return this.meH == null ? 0 : this.meH.TI(v);
    }

    private void Wwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0) {
    }

    static AutoGetterHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static DJISDKCacheHWAbstractionLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheAutoGetterVerifier dJISDKCacheAutoGetterVerifier0, DJISDKCacheKey dJISDKCacheKey0) {
        dJISDKCacheAutoGetterVerifier0.Wwwwwwwwwwwww(dJISDKCacheKey0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0, DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
        this.meE = dJISDKCacheHWAbstractionLayer0;
        this.listenerLayer = dJISDKCacheListenerLayer0;
        this.meG = new ConcurrentHashMap();
        this.meI = new AutoGetterHandler(this, DJISDKCacheThreadManager.dXD());
        this.meH = new DJISDKCacheCenterTimer();
        this.meH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheThreadManager.dXD());
        this.meF = new OnChangeListener() {
            final DJISDKCacheAutoGetterVerifier meN;

            @Override  // dji.sdksharedlib.listener.DJISDKCacheListenerLayer$OnChangeListener
            public void onAdd(DJISDKCacheKey dJISDKCacheKey0) {
                if(dJISDKCacheKey0 == null) {
                    return;
                }
                Message message0 = DJISDKCacheAutoGetterVerifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.meN).obtainMessage(1);
                message0.obj = dJISDKCacheKey0;
                DJISDKCacheAutoGetterVerifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.meN).sendMessage(message0);
            }

            @Override  // dji.sdksharedlib.listener.DJISDKCacheListenerLayer$OnChangeListener
            public void onRemove(DJISDKCacheKey dJISDKCacheKey0) {
            }
        };
        dJISDKCacheListenerLayer0.addOnChangeListener(this.meF);
        DJIEventBusUtil.register(this);
    }

    private void dWb() {
    }

    public int dWc() {
    }

    public int dWd() {
    }

    public void destroy() {
    }

    public void onEvent3BackgroundThread(AbstractionChangeEvent dJISDKCacheHWAbstractionLayer$AbstractionChangeEvent0) {
    }
}

