package dji.midware.transfer.base;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.transfer.FileTransferLog;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

public abstract class FileTransferBase implements FileTransferListener {
    public class TaskRunnable implements Runnable {
        private final FileTransferTask llb;
        private FileTransferListener llc;
        final FileTransferBase lld;

        public TaskRunnable(FileTransferBase fileTransferBase0, FileTransferTask fileTransferTask0, FileTransferListener fileTransferListener0) {
        }

        @Override
        public void run() {
        }
    }

    public final String TAG;
    private static final String lkU;
    private static final String lkV;
    private final String[] lkW;
    private ExecutorService lkX;
    private HashMap lkY;
    private FileTransferTask lkZ;
    protected volatile FileTransferListener lla;
    protected final DeviceType mDeviceType;
    protected final int mReceiveId;

    protected FileTransferBase(DeviceType deviceType0) {
        this(deviceType0, 0);
    }

    protected FileTransferBase(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.transfer.base.FileTransferListener
    public void Uuuuuuuuu(int v, int v1) {
    }

    static FileTransferTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferBase fileTransferBase0, FileTransferTask fileTransferTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferBase fileTransferBase0) {
    }

    @Override  // dji.midware.transfer.base.FileTransferListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
        fileTransferTask0.destroy();
        this.lkY.remove(fileTransferTask0);
        this.lkZ = null;
        if(this.lla != null) {
            this.lla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileTransferTask0);
            this.lla = null;
        }
        this.unlock();
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, FileTransferListener fileTransferListener0) {
    }

    @Override  // dji.midware.transfer.base.FileTransferListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, String s, Ccode ccode0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, CommonTransferFileType arg2, byte[] arg3, FileTransferListener arg4);

    public abstract void dHh();

    protected final void dHm() {
    }

    @Override  // dji.midware.transfer.base.FileTransferListener
    public void do(float f) {
    }

    private void lock() {
        String[] arr_s = this.lkW;
        __monitor_enter(arr_s);
        try {
            FileTransferLog.d("task execute lock...");
            this.lkW[0] = "LOCK";
            while(true) {
            label_4:
                boolean z = this.lkW[0].equals("LOCK");
                break;
            }
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
        if(!z) {
            goto label_12;
        }
        try {
            this.lkW.wait();
            goto label_4;
        }
        catch(InterruptedException interruptedException0) {
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
        try {
            interruptedException0.printStackTrace();
            goto label_4;
        label_12:
            __monitor_exit(arr_s);
            return;
        label_15:
            __monitor_exit(arr_s);
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
        throw throwable0;
    }

    @Override  // dji.midware.transfer.base.FileTransferListener
    public void onStart() {
    }

    private void unlock() {
        String[] arr_s = this.lkW;
        synchronized(arr_s) {
            FileTransferLog.d("task execute unlock...");
            if(this.lkW[0].equals("UNLOCK")) {
                FileTransferLog.e("unlock error");
                return;
            }
            this.lkW[0] = "UNLOCK";
            this.lkW.notifyAll();
            return;
        }
    }
}

