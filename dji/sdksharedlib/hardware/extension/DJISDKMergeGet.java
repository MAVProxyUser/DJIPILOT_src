package dji.sdksharedlib.hardware.extension;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.List;

public abstract class DJISDKMergeGet {
    protected Handler handler;
    protected int kSh;
    protected static final int meK;
    private List mfh;
    protected static final int mfi;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKMergeGet dJISDKMergeGet0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKMergeGet dJISDKMergeGet0, Object object0) {
    }

    private void dWm() {
    }

    protected long dWn() {
        return (long)this.kSh;
    }

    private void fp(Object object0) {
    }

    protected void fq(Object object0) {
        Message message0 = this.handler.obtainMessage(0);
        message0.obj = object0;
        this.handler.sendMessage(message0);
    }

    protected abstract void gj(List arg1);

    class dji.sdksharedlib.hardware.extension.DJISDKMergeGet.1 extends Handler {
        final DJISDKMergeGet mfj;

        dji.sdksharedlib.hardware.extension.DJISDKMergeGet.1(DJISDKMergeGet dJISDKMergeGet0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

