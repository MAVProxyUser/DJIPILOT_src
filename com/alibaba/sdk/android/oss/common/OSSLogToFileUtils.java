package com.alibaba.sdk.android.oss.common;

import android.content.Context;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import java.io.File;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;

public class OSSLogToFileUtils {
    static class WriteCall implements Runnable {
        private Object bms;

        public WriteCall(Object object0) {
        }

        private PrintWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintWriter printWriter0) {
        }

        @Override
        public void run() {
        }
    }

    private static final String bmk;
    private static LogThreadPoolManager bml;
    private static Context bmm;
    private static OSSLogToFileUtils bmn;
    private static File bmo;
    private static SimpleDateFormat bmp;
    private static long bmq;
    private boolean bmr;

    static {
    }

    private OSSLogToFileUtils() {
        this.bmr = true;
    }

    static File Wwwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSLogToFileUtils oSSLogToFileUtils0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSLogToFileUtils oSSLogToFileUtils0, StackTraceElement[] arr_stackTraceElement) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StackTraceElement[] arr_stackTraceElement) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ClientConfiguration clientConfiguration0) {
        OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("init ...", false);
        if(clientConfiguration0 != null) {
            OSSLogToFileUtils.bmq = clientConfiguration0.xe();
        }
        if(OSSLogToFileUtils.bmm != null && OSSLogToFileUtils.bmn != null && (OSSLogToFileUtils.bmo != null && (OSSLogToFileUtils.bmo.exists()))) {
            OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("LogToFileUtils has been init ...", false);
            return;
        }
        OSSLogToFileUtils.bmm = context0.getApplicationContext();
        OSSLogToFileUtils.bmn = OSSLogToFileUtils.getInstance();
        OSSLogToFileUtils.bml.Wwwwwwwwwwwwwwwwwwwwwwwwww(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    public void Xxxxxx(boolean z) {
        this.bmr = z;
    }

    static long access$300() {
    }

    public void deleteLogFile() {
    }

    public static OSSLogToFileUtils getInstance() {
    }

    public static void reset() {
    }

    public void write(Object object0) {
    }

    public static long xq() {
    }

    private long xr() {
    }

    private long xt() {
    }

    public void xu() {
    }

    public void xv() {
    }

    private File xw() {
    }

    static OSSLogToFileUtils xx() {
    }

    static File xy() {
    }

    static SimpleDateFormat xz() {
    }
}

