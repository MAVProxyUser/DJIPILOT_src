package dji.logic.mc;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.params.P3.ParamCfgName;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.DJIEventBusUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIMcHelper implements ParamCfgName {
    static final class SingletonHolder {
        private static DJIMcHelper jSI;

        static {
        }

        static DJIMcHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMcHelper dJIMcHelper0) {
        }

        static DJIMcHelper diO() {
        }
    }

    private static final String TAG;
    private static final int hhQ;
    private final RcModeChannel[] jSA;
    private final ReentrantReadWriteLock jSB;
    private final ReentrantReadWriteLock.ReadLock jSC;
    private final ReentrantReadWriteLock.WriteLock jSD;
    private volatile int jSE;
    private volatile boolean jSF;
    final DataFlycGetParams jSG;
    private static final int jSt;
    private static final int jSu;
    private static final int jSv;
    private static final String[] jSw;
    private static final RcModeChannel[] jSx;
    private static final RcModeChannel[] jSy;
    private final RcModeChannel[] jSz;
    private final Handler mHandler;

    static {
        DJIMcHelper.TAG = DJIMcHelper.class.getSimpleName();
        DJIMcHelper.jSw = new String[]{"g_config.control.control_mode[0]_0", "g_config.control.control_mode[1]_0", "g_config.control.control_mode[2]_0"};
        DJIMcHelper.jSx = new RcModeChannel[]{RcModeChannel.CHANNEL_F, RcModeChannel.CHANNEL_A, RcModeChannel.CHANNEL_P};
        DJIMcHelper.jSy = new RcModeChannel[]{RcModeChannel.CHANNEL_A, RcModeChannel.CHANNEL_S, RcModeChannel.CHANNEL_P};
    }

    private DJIMcHelper() {
        this.jSz = new RcModeChannel[]{RcModeChannel.CHANNEL_F, RcModeChannel.CHANNEL_A, RcModeChannel.CHANNEL_P};
        this.jSA = new RcModeChannel[]{RcModeChannel.CHANNEL_F, RcModeChannel.CHANNEL_A, RcModeChannel.CHANNEL_P};
        this.jSB = new ReentrantReadWriteLock(false);
        this.jSC = this.jSB.readLock();
        this.jSD = this.jSB.writeLock();
        this.jSE = 0x80000000;
        this.jSF = false;
        this.mHandler = new Handler(BackgroundLooper.getLooper(), new Handler.Callback() {
            final DJIMcHelper jSH;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
        this.jSG = new DataFlycGetParams();
    }

    public RcModeChannel HM(int v) {
        RcModeChannel dataOsdGetPushCommon$RcModeChannel0;
        this.jSC.lock();
        if(v >= 0) {
            try {
                if(v >= this.jSz.length) {
                    v = this.jSz.length - 1;
                }
                dataOsdGetPushCommon$RcModeChannel0 = this.jSz[v];
                goto label_9;
            }
            catch(Throwable throwable0) {
                this.jSC.unlock();
                throw throwable0;
            }
        }
        else {
            v = this.jSz.length - 1;
            dataOsdGetPushCommon$RcModeChannel0 = this.jSz[v];
            goto label_9;
        }
        dataOsdGetPushCommon$RcModeChannel0 = this.jSz[v];
    label_9:
        this.jSC.unlock();
        return dataOsdGetPushCommon$RcModeChannel0;
    }

    private boolean Kkkkkkkkkkkkk(ProductType productType0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMcHelper dJIMcHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMcHelper dJIMcHelper0) {
        dJIMcHelper0.diL();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMcHelper dJIMcHelper0) {
    }

    public void destroy() {
        DJIEventBusUtil.fj(this);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    private void diL() {
    }

    private void diM() {

        class dji.logic.mc.DJIMcHelper.2 implements DJIDataCallBack {
            final DJIMcHelper jSH;

            dji.logic.mc.DJIMcHelper.2(DJIMcHelper dJIMcHelper0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void diN() {
    }

    public static DJIMcHelper getInstance() {
    }

    private void init() {
    }

    public boolean isGetted() {
    }

    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        if(DataEvent.ConnectLose == dataEvent0) {
            this.diN();
            this.jSF = false;
            this.jSE = 0x80000000;
            this.mHandler.removeMessages(0x1000);
        }
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }
}

