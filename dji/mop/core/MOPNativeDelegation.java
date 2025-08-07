package dji.mop.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.dji.frame.util.V_FileUtil;
import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.midware.mop.MopReceiveData;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MOPNativeDelegation {
    static class Inner {
        private static MOPNativeDelegation ltk;

        static {
        }

        static MOPNativeDelegation dKh() {
        }
    }

    private static final String TAG;
    private String fileName;
    private Handler handler;
    private volatile boolean ibW;
    private CountDownLatch kfe;
    private static final int lta;
    private static final int ltb;
    private static int ltc;
    private static String ltd;
    RandomAccessFile lte;
    RandomAccessFile ltf;
    private volatile Semaphore ltg;
    public HandlerThread lth;

    static {
    }

    private MOPNativeDelegation() {

        class dji.mop.core.MOPNativeDelegation.1 extends Handler {
            final MOPNativeDelegation lti;

            dji.mop.core.MOPNativeDelegation.1(MOPNativeDelegation mOPNativeDelegation0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    MOPNativeDelegation(dji.mop.core.MOPNativeDelegation.1 mOPNativeDelegation$10) {
    }

    private File W(String s, String s1) {
        File file0 = new File(s);
        File file1 = new File(file0, s1);
        if(!file0.exists()) {
            file0.mkdirs();
        }
        if(!file1.exists()) {
            try {
                file1.createNewFile();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
            return file1;
        }
        return file1;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MopReceiveData mopReceiveData0) {
        if(this.ltf == null) {
            try {
                this.ltf = new RandomAccessFile(this.W(MOPNativeDelegation.ltd, this.fileName), "rw");
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileNotFoundException0.printStackTrace();
            }
        }
        try {
            if(this.ltf.getFilePointer() < 0xA00000L) {
                this.ltf.write(mopReceiveData0.getData(), mopReceiveData0.getOffset(), mopReceiveData0.getLength());
            }
            else if(this.lte.getFilePointer() >= this.ltf.getFilePointer() && this.ltf.getFilePointer() >= 0xA00000L) {
                DJILog.logWriteI(MOPNativeDelegation.TAG, "beyond max buff", "MOP");
                this.ltf.seek(0L);
                this.lte.seek(0L);
            }
        }
        catch(IOException iOException0) {
            DJILog.logWriteE(MOPNativeDelegation.TAG, iOException0.toString(), "MOP");
        }
        if(this.ltg.availablePermits() <= 0) {
            this.ltg.release();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MOPNativeDelegation mOPNativeDelegation0, MopReceiveData mopReceiveData0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MOPNativeDelegation mOPNativeDelegation0, String s) {
    }

    static String access$300() {
    }

    public int checkHWStatus() {

        class dji.mop.core.MOPNativeDelegation.2 implements DJIGetCallback {
            final MOPNativeDelegation lti;
            final AtomicInteger ltj;
            final CountDownLatch val$latch;

            dji.mop.core.MOPNativeDelegation.2(MOPNativeDelegation mOPNativeDelegation0, AtomicInteger atomicInteger0, CountDownLatch countDownLatch0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void clear() {
        DJIEventBusUtil.fj(this);
        this.handler.removeCallbacksAndMessages(null);
        this.lth.quitSafely();
        V_FileUtil.Illlllllllll(MOPNativeDelegation.ltd, this.fileName);
    }

    public static MOPNativeDelegation dKg() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onRecieveData(MopReceiveData mopReceiveData0) {
        Message message0 = Message.obtain(this.handler);
        message0.what = 1;
        message0.obj = mopReceiveData0;
        this.handler.sendMessage(message0);
    }

    public byte[] receiveData(int v) {
    }

    public int sendData(byte[] arr_b, int v) {
    }

    public int shutdown() {
    }

    private void zL(String s) {
    }
}

