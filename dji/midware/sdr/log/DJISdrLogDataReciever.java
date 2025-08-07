package dji.midware.sdr.log;

import android.os.Handler;
import android.os.HandlerThread;
import dji.log.DJILogHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;

public class DJISdrLogDataReciever {
    static class LogRecorder {
        private static final int LOG_CACHE_SIZE;
        private static final String SDR_FILE_PREX;
        private static final String SDR_LOG_DIR_NAME;
        private WorkHandlerProvider mHandlerProvider;
        private byte[] mLogCacheBuffer;
        private int mLogCurrentSize;
        private FileOutputStream mLogWriteOps;
        private String mSdrFileEnd;
        private String mSdrLogFileName;
        private static SimpleDateFormat sFileNameFormat;

        static {
        }

        public LogRecorder(String s, WorkHandlerProvider dJISdrLogDataReciever$WorkHandlerProvider0) {
        }

        static String access$100(LogRecorder dJISdrLogDataReciever$LogRecorder0) {
        }

        static FileOutputStream access$400(LogRecorder dJISdrLogDataReciever$LogRecorder0) {
            return dJISdrLogDataReciever$LogRecorder0.mLogWriteOps;
        }

        private void checkLogDir() {
        }

        public void createLogFile() {
        }

        public String getAbsLogPath() {
        }

        public void onDestory() {
        }

        public void onRecvPortLog(byte[] arr_b, int v, int v1) {

            class dji.midware.sdr.log.DJISdrLogDataReciever.LogRecorder.1 implements Runnable {
                final byte[] val$writeLogs;

                dji.midware.sdr.log.DJISdrLogDataReciever.LogRecorder.1(LogRecorder dJISdrLogDataReciever$LogRecorder0, byte[] arr_b) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    interface WorkHandlerProvider {
        Handler getWorkHandler();
    }

    private static boolean DEBUG;
    private static String TAG;
    private static DJISdrLogDataReciever instance;
    public static volatile boolean isCanRecordLog;
    public static volatile boolean isOpenSdrLog;
    private static volatile boolean isRecieveLog;
    private LogRecorder mARM0LogRecorder;
    private static WeakReference mContext;
    private LogRecorder mDSP0LogRecorder;
    private LogRecorder mDSP1LogRecorder;
    private LogRecorder mDSP2LogRecorder;
    private WorkHandlerProvider mHandlerProvider;
    private Handler mLogHandler;
    private HandlerThread mWriteLogThread;
    private static final String sdCardRoot;

    static {
    }

    static Handler access$000(DJISdrLogDataReciever dJISdrLogDataReciever0) {
        return dJISdrLogDataReciever0.mLogHandler;
    }

    static boolean access$200() {
    }

    static String access$300() {
        return DJISdrLogDataReciever.TAG;
    }

    public static void checkStorage() {
        String s = System.getenv("EXTERNAL_STORAGE");
        File file0 = new File(s);
        if(DJISdrLogDataReciever.DEBUG) {
            DJILogHelper.getInstance().LOGD("DJISdrLogDataReciever", "checkStorage extStore= " + s, false, true);
            DJILogHelper.getInstance().LOGD("DJISdrLogDataReciever", "checkStorage f_exts= " + file0.exists(), false, true);
        }
        String s1 = System.getenv("SECONDARY_STORAGE");
        File file1 = new File(s1);
        if(DJISdrLogDataReciever.DEBUG) {
            DJILogHelper.getInstance().LOGD("DJISdrLogDataReciever", "checkStorage secStore= " + s1, false, true);
            DJILogHelper.getInstance().LOGD("DJISdrLogDataReciever", "checkStorage f_secs= " + file1.exists(), false, true);
        }
    }

    private void checkWriteThreadValid() {
    }

    public void createLogFiles() {
        if(!DJISdrLogDataReciever.isOpenSdrLog) {
            return;
        }
        this.mARM0LogRecorder.createLogFile();
        this.mDSP0LogRecorder.createLogFile();
        this.mDSP1LogRecorder.createLogFile();
        this.mDSP2LogRecorder.createLogFile();
    }

    private long getAvailableStore(String s) {
    }

    public static DJISdrLogDataReciever getInstance() {
    }

    public boolean getIsRecieveFlag() {
        return DJISdrLogDataReciever.isRecieveLog;
    }

    private void initLogFile() {
    }

    private void onAoaRecvLogPort(byte[] arr_b, int v, int v1, LogRecorder dJISdrLogDataReciever$LogRecorder0) {
    }

    public void onAoaRecvLogPort1(byte[] arr_b, int v, int v1) {
        this.onAoaRecvLogPort(arr_b, v, v1, this.mARM0LogRecorder);
    }

    public void onAoaRecvLogPort2(byte[] arr_b, int v, int v1) {
    }

    public void onAoaRecvLogPort3(byte[] arr_b, int v, int v1) {
    }

    public void onAoaRecvLogPort4(byte[] arr_b, int v, int v1) {
    }

    public void onDestroy() {
    }

    public void onRecvLogPort1(byte[] arr_b, int v) {
        this.onAoaRecvLogPort1(arr_b, 0, v);
    }

    public void onRecvLogPort2(byte[] arr_b, int v) {
    }

    public void onRecvLogPort3(byte[] arr_b, int v) {
    }

    public void scanLogFile() {
    }

    class dji.midware.sdr.log.DJISdrLogDataReciever.1 implements WorkHandlerProvider {
        dji.midware.sdr.log.DJISdrLogDataReciever.1(DJISdrLogDataReciever dJISdrLogDataReciever0) {
        }

        @Override  // dji.midware.sdr.log.DJISdrLogDataReciever$WorkHandlerProvider
        public Handler getWorkHandler() {
        }
    }

}

