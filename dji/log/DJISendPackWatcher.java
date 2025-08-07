package dji.log;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.packages.P3.Pack;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.data.packages.P3.SendPack;

public class DJISendPackWatcher {
    static final class SingletonHolder {
        private static final DJISendPackWatcher mInstance;

        static {
        }

        static DJISendPackWatcher access$000() {
            return SingletonHolder.mInstance;
        }
    }

    private static final boolean DEBUG_TEST;
    private static final int MSG_DUMPFPS;
    private static final int MSG_DUMPINFO;
    private static final int MSG_DUMPPACK;
    private static final String TAG;
    private volatile int mBeforeDisplayCodec;
    private volatile int mBeforeQueneOutCodec;
    private volatile int mBeforeQueneToCodec;
    private volatile long mBeforeRecvLength;
    private volatile long mBeforeSendLength;
    private Handler mHandler;
    private volatile int mTotalDisplayCodec;
    private volatile int mTotalQueneOutCodec;
    private volatile int mTotalQueneToCodec;
    private volatile long mTotalReceviceLength;
    private volatile long mTotalSendLength;

    private DJISendPackWatcher() {

        class dji.log.DJISendPackWatcher.1 implements Handler.Callback {
            dji.log.DJISendPackWatcher.1(DJISendPackWatcher dJISendPackWatcher0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    DJISendPackWatcher(dji.log.DJISendPackWatcher.1 dJISendPackWatcher$10) {
    }

    static long access$100(DJISendPackWatcher dJISendPackWatcher0) {
    }

    static long access$200(DJISendPackWatcher dJISendPackWatcher0) {
    }

    static long access$202(DJISendPackWatcher dJISendPackWatcher0, long v) {
        dJISendPackWatcher0.mBeforeSendLength = v;
        return v;
    }

    static long access$300(DJISendPackWatcher dJISendPackWatcher0) {
    }

    static long access$400(DJISendPackWatcher dJISendPackWatcher0) {
    }

    static long access$402(DJISendPackWatcher dJISendPackWatcher0, long v) {
        dJISendPackWatcher0.mBeforeRecvLength = v;
        return v;
    }

    static Handler access$500(DJISendPackWatcher dJISendPackWatcher0) {
    }

    public static DJISendPackWatcher getInstance() {
    }

    public void loge(String s) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void printfFrame(int v, long v1) {
    }

    public void watchCmd(SendPack sendPack0) {
    }

    public void watchCodecIn(int v) {
    }

    public void watchCodecOut(int v) {
    }

    public void watchDisplay(int v) {
    }

    public void watchPack(Pack pack0) {
        if((pack0 instanceof SendPack)) {
            this.mTotalSendLength += (long)pack0.getLength();
            return;
        }
        if((pack0 instanceof RecvPack)) {
            this.mTotalReceviceLength += (long)pack0.getLength();
        }
    }

    public void watchPack(boolean z, int v) {
    }
}

