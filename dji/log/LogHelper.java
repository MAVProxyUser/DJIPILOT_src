package dji.log;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import dji.midware.data.config.P3.DeviceType;
import java.lang.ref.WeakReference;
import java.util.HashMap;

class LogHelper {
    static class LogHandler extends Handler {
        private final WeakReference mOutCls;

        public LogHandler(LogHelper logHelper0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    static class LogHandlerThread extends HandlerThread {
        public LogHandlerThread(String s) {
            this(s, 1);
        }

        public LogHandlerThread(String s, int v) {
        }
    }

    static class LogUIHandler extends Handler {
        private final WeakReference mOutCls;

        public LogUIHandler(LogHelper logHelper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String LOG_FORMAT;
    protected static final int MAX_LINES;
    private static final int MSG_ID_UPDATE_LOG;
    private static final String STR_NULL;
    private static final String STR_UNKNOWN;
    private HashMap list;
    private volatile boolean mClosed;
    private Context mContext;
    private volatile boolean mInit;
    private static LogHelper mIntance;
    private static String mLog;
    private LogDialog mLogDialog;
    private LogHandler mLogHandler;
    private LogHandlerThread mLogThread;
    private final LogUIHandler mLogUIHandler;

    static {
    }

    private LogHelper(Context context0) {
        this.mLogHandler = null;
        this.mLogThread = null;
        this.mContext = null;
        this.mInit = false;
        this.mLogDialog = null;
        this.mClosed = true;
        this.list = new HashMap();
        this.mLogUIHandler = new LogUIHandler(this);
        if(DJILog.controller().print) {
            this.initializeHelper(context0);
        }
    }

    static boolean access$000(LogHelper logHelper0) {
    }

    static String access$100() {
    }

    static void access$200(LogHelper logHelper0, String s) {
    }

    static void access$300(LogHelper logHelper0) {
    }

    protected void autoHandle() {
    }

    private boolean canDo() {
    }

    protected void closeLog() {
    }

    protected static LogHelper createIntance(Context context0) {
    }

    private void finalizeHelper() {
    }

    protected static LogHelper getIntance() {
        __monitor_enter(LogHelper.class);
        __monitor_exit(LogHelper.class);
        return LogHelper.mIntance;
    }

    private void hideDialog() {
    }

    private void initializeHelper(Context context0) {
        synchronized(this) {
            if(!this.mInit) {
                this.mContext = context0.getApplicationContext();
                this.mLogThread = new LogHandlerThread("djilog-1");
                this.mLogThread.start();
                this.mLogHandler = new LogHandler(this, this.mLogThread.getLooper());
                this.mClosed = true;
                this.mInit = true;
                this.showDialog("<< log dump start now >>");
            }
        }
    }

    protected void openLog() {
    }

    private void showDialog(String s) {
        if(this.mLogDialog == null) {
            this.mLogDialog = new LogDialog(this.mContext);
        }
        if(!this.mClosed) {
            if(this.mLogDialog != null && !this.mLogDialog.isShowing()) {
                this.mLogDialog.show();
                Log.d("", "click show");
            }
            this.mLogDialog.updateLog(s);
        }
    }

    protected void updateLog() {
    }

    protected void updateLog(DeviceType deviceType0, String s) {
    }

    private void updateLogInternal() {
    }
}

