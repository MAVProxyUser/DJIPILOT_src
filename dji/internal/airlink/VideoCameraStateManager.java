package dji.internal.airlink;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public abstract class VideoCameraStateManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State ASYNC;
        public static final enum State FAIL;
        public static final enum State INIT;
        public static final enum State SUCCESS;
        private static final State[] jmk;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    private final int MAX_ERR_CNT;
    private static final int RETRY;
    protected Handler handler;
    private volatile State jmf;
    private int jmg;
    private static final int jmh;
    private static final int jmi;

    public VideoCameraStateManager(Looper looper0) {

        class dji.internal.airlink.VideoCameraStateManager.1 extends Handler {
            final VideoCameraStateManager jmj;

            dji.internal.airlink.VideoCameraStateManager.1(VideoCameraStateManager videoCameraStateManager0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.internal.airlink.VideoCameraStateManager.2 implements DJIDataCallBack {
            final VideoCameraStateManager jmj;
            final InnerCallback val$callback;

            dji.internal.airlink.VideoCameraStateManager.2(VideoCameraStateManager videoCameraStateManager0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.jmj.eN(object0)) {
                    this.jmj.eM(object0);
                    VideoCameraStateManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmj);
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                VideoCameraStateManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmj);
                VideoCameraStateManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmj);
                CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0) {
        int v = videoCameraStateManager0.jmg;
        videoCameraStateManager0.jmg = v + 1;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraStateManager videoCameraStateManager0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected abstract void cWs();

    private void cWt() {
        this.jmf = State.FAIL;
        this.handler.removeMessages(1);
    }

    private void cWu() {
    }

    protected abstract DJIDataSyncListener cWv();

    protected abstract boolean cWw();

    protected abstract boolean cWx();

    private void cWy() {
    }

    public void destroy() {
    }

    protected abstract void eM(Object arg1);

    protected abstract boolean eN(Object arg1);
}

