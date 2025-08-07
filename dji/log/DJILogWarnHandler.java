package dji.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class DJILogWarnHandler {
    private static final String INVALID_EMPTY_KEY;
    private static final int STATISTICS_INIT;
    private static final int WARN_BORDER;
    private static final int WARN_CONTENT_CUT_OUT_LENGTH;
    private static final int WARN_KEY_LENGTH;
    private static final int WARN_TIME_MILLIS;
    private Context context;
    public AtomicLong d;
    public AtomicLong e;
    private Handler handler;
    private ConcurrentHashMap hashKeyStatistics;
    private ConcurrentHashMap hashKeyTimeStatistics;
    public AtomicLong i;
    public AtomicLong v;
    public AtomicLong w;

    DJILogWarnHandler(Context context0) {
    }

    DJILogWarnHandler(Context context0, Looper looper0) {
        this.hashKeyStatistics = new ConcurrentHashMap();
        this.hashKeyTimeStatistics = new ConcurrentHashMap();
        this.v = new AtomicLong();
        this.d = new AtomicLong();
        this.i = new AtomicLong();
        this.w = new AtomicLong();
        this.e = new AtomicLong();
        this.context = context0.getApplicationContext();
        this.handler = new Handler(looper0);
    }

    static Context access$000(DJILogWarnHandler dJILogWarnHandler0) {
    }

    private void consoleWarn(String s, String s1) {
        DJILog.e(("DJIWarn│" + s), s1, new Object[0]);
    }

    private void dispatchWarn(String s, String s1, String s2) {
    }

    private void emptyKeyWarn(String s, String s1) {
    }

    void handleWarnKey(String s, String s1) {
    }

    private void highFrequencyWarn(String s, String s1, float f) {
    }

    private void toastWarn(String s) {
        this.handler.post(new Runnable(s) {
            final String val$warn;

            {
                DJILogWarnHandler.this = dJILogWarnHandler0;
                this.val$warn = s;
                super();
            }

            @Override
            public void run() {
            }
        });
    }

    private void tooLongKeyWarn(String s, String s1) {
        this.dispatchWarn(TextUtils.substring(s, 0, 30) + "...", s1, "关键字长度为" + s.length());
    }
}

