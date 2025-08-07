package dji.sdksharedlib.hardware.extension;

import android.os.Handler;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public abstract class DJISDKCacheSubscription {
    private static final int SECOND;
    private static final String TAG;
    private static Handler handler;
    protected DJIDataCallBack lqE;
    protected Runnable mfd;
    protected Runnable mfe;
    protected boolean mff;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheSubscription dJISDKCacheSubscription0) {
    }

    protected abstract void dSA();

    protected abstract void dSz();

    private void dWj() {
        Handler handler0 = DJISDKCacheSubscription.handler;
        if(handler0 != null) {
            handler0.removeCallbacks(this.mfe);
            DJISDKCacheSubscription.handler.postDelayed(this.mfe, 10000L);
        }
    }

    public boolean dWk() {
    }

    private void dWl() {
        synchronized(this) {
            if(DJISDKCacheSubscription.handler != null) {
                DJISDKCacheSubscription.handler.postDelayed(this.mfe, 10000L);
                this.mff = true;
            }
        }
    }

    public void destroy() {
    }

    public void start() {
    }

    public void stop() {
    }

    class dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription.1 implements DJIDataCallBack {
        final DJISDKCacheSubscription mfg;

        dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription.1(DJISDKCacheSubscription dJISDKCacheSubscription0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
            DJISDKCacheSubscription.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mfg);
        }
    }


    class dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription.2 implements Runnable {
        final DJISDKCacheSubscription mfg;

        dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription.2(DJISDKCacheSubscription dJISDKCacheSubscription0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription.3 implements Runnable {
        final DJISDKCacheSubscription mfg;

        dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription.3(DJISDKCacheSubscription dJISDKCacheSubscription0) {
        }

        @Override
        public void run() {
        }
    }

}

