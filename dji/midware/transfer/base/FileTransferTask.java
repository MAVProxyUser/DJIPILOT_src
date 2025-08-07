package dji.midware.transfer.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.log.DJILogUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonTransferFileData;
import dji.midware.data.model.P3.DataCommonTransferFileRequest;
import dji.midware.data.model.P3.DataRcGetPushFlowControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FileTransferTask {
    class FileTransferThread extends Thread {
        private long cTa;
        public volatile boolean isPause;
        final FileTransferTask llD;
        private MappedByteBuffer llF;

        FileTransferThread(FileTransferTask fileTransferTask0) {
        }

        public void Ik() {
        }

        public boolean dHz() {
        }

        public byte[] getData() {
        }

        public void quit() {
        }

        @Override
        public void run() {
        }
    }

    class TransferHandler extends Handler {
        final FileTransferTask llD;

        private TransferHandler(FileTransferTask fileTransferTask0, Looper looper0) {
        }

        TransferHandler(Looper looper0, dji.midware.transfer.base.FileTransferTask.1 fileTransferTask$10) {
            this(fileTransferTask0, looper0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private volatile boolean Ccc;
    private volatile boolean bJw;
    private static final int jRm;
    private static final int jkW;
    private static final int jkY;
    private static final int jla;
    private int kpF;
    private CommonTransferFileType kpH;
    private CommonTransferVerifyType kpJ;
    long lkg;
    long lki;
    long lkj;
    int lkz;
    private int llA;
    boolean llB;
    long llC;
    private static final int llf;
    private static final int llg;
    private static final int llh;
    private static final int lli;
    private static final int llj;
    FileTransferStrategies llk;
    private byte[] lll;
    FileTransferListener llm;
    FileTransferThread lln;
    private TransferHandler llo;
    AtomicInteger llp;
    boolean[] llq;
    volatile int llr;
    int lls;
    int llt;
    int llu;
    private int llv;
    volatile int llw;
    private CommonTransferProtocolType llx;
    int[] lly;
    private IPacketHandler llz;
    private File mFile;
    private String mFileName;
    private HandlerThread mHandlerThread;
    DeviceType mReceiveType;
    int mReceiverId;

    void LOGD(String s) {
    }

    void LOGE(String s) {
    }

    void RW(int v) {
    }

    private void RX(int v) {
    }

    void RY(int v) throws InterruptedException {
    }

    public FileTransferTask Wwwww(DeviceType deviceType0) {
    }

    static IPacketHandler Wwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
        return fileTransferTask0.Ccc;
    }

    public FileTransferTask Wwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
        this.mReceiveType = deviceType0;
        this.mReceiverId = v;
        return this;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
        return fileTransferTask0.llv;
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static TransferHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
        fileTransferTask0.dHp();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v, int v1, List list0) {
        fileTransferTask0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, list0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, boolean z) {
    }

    public FileTransferTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferStrategies fileTransferStrategies0) {
        this.llk = fileTransferStrategies0;
        return this;
    }

    static CommonTransferProtocolType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, CommonTransferProtocolType iTransferFileObject$CommonTransferProtocolType0) {
    }

    static CommonTransferVerifyType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, CommonTransferVerifyType iTransferFileObject$CommonTransferVerifyType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v, byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, boolean z) {
    }

    public FileTransferTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferListener fileTransferListener0) {
    }

    public FileTransferTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, CommonTransferFileType iTransferFileObject$CommonTransferFileType0, byte[] arr_b) {
    }

    public FileTransferTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s, CommonTransferFileType iTransferFileObject$CommonTransferFileType0, byte[] arr_b1) {
    }

    private void cWa() {
    }

    void cWe() {
    }

    public int[] dHn() {
        return this.lly;
    }

    public boolean dHo() {
    }

    private void dHp() {
        this.LOGD("rewind transfer retry times:" + this.llA + " max times:" + this.llk.transferVerifyMaxTimes);
        if(DJIEventBusUtil.getDefault().isRegistered(this)) {
            DJIEventBusUtil.getDefault().unregister(this);
        }
        if(!this.lln.isInterrupted()) {
            this.lln.quit();
        }
        TransferHandler fileTransferTask$TransferHandler0 = this.llo;
        if(fileTransferTask$TransferHandler0 != null) {
            fileTransferTask$TransferHandler0.removeCallbacksAndMessages(null);
        }
        IPacketHandler iPacketHandler0 = this.llz;
        if(iPacketHandler0 != null) {
            iPacketHandler0.destroy();
        }
        this.lls = 0;
        this.llr = 0;
        this.lki = 0L;
        this.lkj = 0L;
        this.lkg = 0L;
        this.llC = 0L;
        this.lln = new FileTransferThread(this);
        this.vb(true);
    }

    private boolean dHq() {
    }

    private void dHr() {
    }

    private void dHs() {

        class dji.midware.transfer.base.FileTransferTask.1 implements DJIDataCallBack {
            final DataCommonTransferFileRequest jlX;
            final FileTransferTask llD;

            dji.midware.transfer.base.FileTransferTask.1(FileTransferTask fileTransferTask0, DataCommonTransferFileRequest dataCommonTransferFileRequest0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public long dHt() {
    }

    public long dHu() {
    }

    public long dHv() {
    }

    public long dHw() {
    }

    private void dHx() {

        class dji.midware.transfer.base.FileTransferTask.2 implements DJIDataCallBack {
            final FileTransferTask llD;

            dji.midware.transfer.base.FileTransferTask.2() {
                FileTransferTask.this = fileTransferTask0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                FileTransferTask.this.LOGD("校验文件失败");
                FileTransferTask.Wwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask.this);
                if(FileTransferTask.Wwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask.this) < FileTransferTask.this.llk.transferVerifyMaxTimes && FileTransferTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask.this) != null) {
                    FileTransferTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask.this).sendEmptyMessageDelayed(6, 1000L);
                    return;
                }
                if(FileTransferTask.this.llm != null) {
                    FileTransferTask.this.llm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask.this, "verify file failed", ccode0);
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                FileTransferTask.this.LOGD("校验文件成功");
                if(FileTransferTask.this.llm != null) {
                    FileTransferTask.this.llm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask.this);
                }
            }
        }

    }

    boolean dHy() {
    }

    public void destroy() {
        synchronized(this) {
            if(this.Ccc) {
                this.LOGD("task is destroyed, exception stack:");
                this.LOGD(DJILogUtils.getCurrentStack());
                return;
            }
            goto label_6;
        }
        return;
        try {
        label_6:
            this.Ccc = true;
            this.LOGD("Task Destroy");
            if(!this.lln.isInterrupted()) {
                this.lln.quit();
            }
            if(DJIEventBusUtil.getDefault().isRegistered(this)) {
                DJIEventBusUtil.getDefault().unregister(this);
            }
            if(this.llo != null) {
                this.llo.removeCallbacksAndMessages(null);
                this.llo = null;
            }
            this.mHandlerThread.quit();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public void onEvent3BackgroundThread(DataCommonTransferFileData dataCommonTransferFileData0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushFlowControl dataRcGetPushFlowControl0) {
        this.vc(((boolean)(dataRcGetPushFlowControl0.canSendFlow() ^ 1)));
    }

    public void start() {
    }

    private void vb(boolean z) {
    }

    protected void vc(boolean z) {
    }

    public void zD(String s) {
    }

    class dji.midware.transfer.base.FileTransferTask.3 {
        static final int[] jma;
        static final int[] llE;

        static {
        }
    }

}

