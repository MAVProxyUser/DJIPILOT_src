package dji.log;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.log.third.Logger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class DJILogHelper {
    class LogHandler extends Handler {
        public LogHandler(DJILogHelper dJILogHelper0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            if(message0.what == 0) {
                DJILogHelper.access$000(DJILogHelper.this, ((DJILogEntry)message0.obj));
            }
        }
    }

    protected static boolean DEBUGGABLE;
    public static DJILogHelper INSTANCE;
    private static final long INTERVAL_TIME_PUT_TO_MEMORY;
    private static final int MSG_LOG_TO_CACHE;
    protected static boolean OPEN;
    private static final int TRANSACTION_MAX_SIZE;
    private static final int TRANSACTION_SIZE;
    private DJILogConsolePrinter consolePrinter;
    private Controller controller;
    private long currentTimePutToMemory;
    SimpleDateFormat dateFormat;
    private DJILogFileManager fileManager;
    private static String[] filterTag;
    private LogHandler handler;
    private DJILogWarnHandler mConsoleWarnHandler;
    private DJILogWarnHandler mFileManagerHandler;
    private List mInterceptors;
    private List memoryCache;

    static {
    }

    private DJILogHelper() {
        this.memoryCache = new LinkedList();
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss:SSS");
    }

    public void LOGD(String s, String s1) {
        this.d(s, s1, new Object[0]);
    }

    public void LOGD(String s, String s1, String s2) {
    }

    public void LOGD(String s, String s1, boolean z, boolean z1) {
        if(this.checkTagFilter(s)) {
            return;
        }
        this.d(s, s1, new Object[0]);
        if(!DJILogHelper.OPEN) {
            return;
        }
        if(z) {
            this.saveLog(s, s1);
        }
    }

    public void LOGE(String s, String s1) {
    }

    public void LOGE(String s, String s1, String s2) {
    }

    public void LOGE(String s, String s1, boolean z, boolean z1) {
    }

    public void LOGI(String s, String s1) {
    }

    public void LOGI(String s, String s1, String s2) {
        this.i(s, s1, new Object[0]);
        this.saveLog(4, s, s1, s2);
    }

    public void LOGI(String s, String s1, boolean z, boolean z1) {
    }

    public void NFZSavedLOGE(String s, String s1, boolean z, boolean z1) {
    }

    static void access$000(DJILogHelper dJILogHelper0, DJILogEntry dJILogEntry0) {
    }

    void addInterceptors(Interceptor interceptor0) {
        List list0 = this.mInterceptors;
        if(list0 != null) {
            list0.add(interceptor0);
        }
    }

    public void autoHandle() {
    }

    private boolean checkTagFilter(String s) {
    }

    public void closeLog() {
    }

    public Controller controller() {
    }

    private String createMessage(String s, Object[] arr_object) {
    }

    void d(String s, String s1, Throwable throwable0, Object[] arr_object) {
        this.dispatchLog(3, s, s1, throwable0, arr_object);
    }

    void d(String s, String s1, Object[] arr_object) {
    }

    private void dispatchLog(int v, String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    void dispatchLogCache(int v, String s, String s1, String s2) {
    }

    void e(String s, String s1, Throwable throwable0, Object[] arr_object) {
        this.dispatchLog(6, s, s1, throwable0, arr_object);
    }

    void e(String s, String s1, Object[] arr_object) {
        this.dispatchLog(6, s, s1, null, arr_object);
    }

    void flush() {
        if(this.memoryCache.size() > 0) {
            LinkedList linkedList0 = new LinkedList();
            linkedList0.addAll(this.memoryCache);
            this.memoryCache.clear();
            this.fileManager.saveLog(linkedList0);
        }
    }

    private String getCachePath() {
        return this.getCachePath(null);
    }

    private String getCachePath(String s) {
    }

    public static DJILogHelper getInstance() {
        Class class0 = DJILogHelper.class;
        synchronized(class0) {
            if(DJILogHelper.INSTANCE == null) {
                DJILogHelper.INSTANCE = new DJILogHelper();
                DJILogHelper dJILogHelper0 = DJILogHelper.INSTANCE;
                dJILogHelper0.consolePrinter = new DJILogConsolePrinter();
                DJILogHelper dJILogHelper1 = DJILogHelper.INSTANCE;
                dJILogHelper1.fileManager = new DJILogFileManager();
            }
            return DJILogHelper.INSTANCE;
        }
    }

    public String getLogName() {
        return this.fileManager.generateFileName();
    }

    public String getLogParentDir() {
    }

    long[] getPriorityRatio() {
    }

    String getRootDirectory() {
    }

    void i(String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    void i(String s, String s1, Object[] arr_object) {
    }

    void init(Context context0) {
    }

    void init(Context context0, DJILogFileConfig dJILogFileConfig0, DJILogConsoleConfig dJILogConsoleConfig0) {
        HandlerThread handlerThread0 = new HandlerThread("LogHandlerThread");
        handlerThread0.start();
        this.mConsoleWarnHandler = new DJILogWarnHandler(context0, handlerThread0.getLooper());
        this.mFileManagerHandler = new DJILogWarnHandler(context0, handlerThread0.getLooper());
        this.handler = new LogHandler(this, handlerThread0.getLooper());
        this.initLogHelper(context0, dJILogFileConfig0, dJILogConsoleConfig0);
    }

    private void initForOld(Context context0) {
    }

    private void initLogConfig(DJILogFileConfig dJILogFileConfig0) {
    }

    private void initLogHelper(Context context0, DJILogFileConfig dJILogFileConfig0, DJILogConsoleConfig dJILogConsoleConfig0) {
        this.mInterceptors = new ArrayList();
        this.initLogConfig(dJILogFileConfig0);
        this.initManagers(context0, dJILogFileConfig0, dJILogConsoleConfig0);
        this.initForOld(context0);
        Logger.init("DJIGo").methodCount(10).methodOffset(1);
    }

    private void initManagers(Context context0, DJILogFileConfig dJILogFileConfig0, DJILogConsoleConfig dJILogConsoleConfig0) {
        this.consolePrinter.init(context0, dJILogConsoleConfig0);
        this.fileManager.init(context0, dJILogFileConfig0);
    }

    public void logNoVideoData() {
        this.saveExtraLog(DJILogUtils.formatNow("yyyy-MM-dd HH:mm:ss") + ": no video data", "NO_VIDEO");
    }

    public Controller newController() {
    }

    private void nfzSaveCrashInfo2File(String s) {
    }

    private DJILogEntry obtainLogEntry(int v, String s, String s1, String s2) {
    }

    public void pJson(String s) {
    }

    public void pLogD(String s, Object object0) {
    }

    public void pLogD(String s, String s1, Object[] arr_object) {
    }

    public void pLogDFile(String s, String s1, Object object0) {
        String s2 = "null";
        if(DJILogHelper.DEBUGGABLE) {
            if(object0 == null) {
                Logger.t(s).d("null");
            }
            else {
                Logger.t(s).d(object0);
            }
        }
        if(object0 != null) {
            s2 = object0.getClass().isArray() ? Arrays.deepToString(((Object[])object0)) : object0.toString();
        }
        this.dispatchLogCache(3, s, s2, this.fileManager.getCachePath(s1));
    }

    public void pLogDFile(String s, String s1, String s2, Object[] arr_object) {
    }

    public void pLogE(String s, int v, String s1, Object[] arr_object) {
    }

    public void pLogE(String s, String s1, Object[] arr_object) {
    }

    public void pLogE(String s, Throwable throwable0, String s1, Object[] arr_object) {
    }

    public void pLogEFile(String s, String s1, String s2, Object[] arr_object) {
    }

    public void pLogI(String s, String s1, Object[] arr_object) {
    }

    public void pLogIFile(String s, String s1, String s2, Object[] arr_object) {
    }

    public void pXml(String s) {
    }

    void println(int v, String s, String s1) {
    }

    private void putLogCacheToMemory(DJILogEntry dJILogEntry0) {
        this.memoryCache.add(dJILogEntry0);
        if(this.memoryCache.size() >= 20 && (dJILogEntry0.elapsedTime > 100L || this.memoryCache.size() >= 200)) {
            this.flush();
        }
    }

    void removeInterceptors(Interceptor interceptor0) {
        if(this.mInterceptors != null && (this.mInterceptors.contains(interceptor0))) {
            this.mInterceptors.remove(interceptor0);
        }
    }

    void saveExtraLog(String s, String s1) {
    }

    void saveExtraLog(String s, String s1, String s2) {
        this.dispatchLogCache(3, s, s1, this.fileManager.getExtraPath(s2));
    }

    void saveLog(int v, String s, String s1, String s2) {
    }

    void saveLog(String s) {
    }

    void saveLog(String s, String s1) {
    }

    void saveLog(String s, String s1, String s2) {
    }

    public void setController(Controller controller0) {
        this.controller = controller0;
    }

    void showView(String s) {
    }

    void v(String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    void v(String s, String s1, Object[] arr_object) {
    }

    void w(String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    void w(String s, String s1, Object[] arr_object) {
        this.dispatchLog(5, s, s1, null, arr_object);
    }

    public void writeMapLog(String s) {
    }
}

