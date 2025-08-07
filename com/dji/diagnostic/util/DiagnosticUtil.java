package com.dji.diagnostic.util;

import android.os.Environment;
import dji.common.log.LogCmdReceiver;
import dji.common.log.LogExportSelect;
import dji.common.log.LogPushInfoRequest;
import dji.log.DJILog;
import java.io.File;
import java.util.HashMap;
import java.util.List;

public class DiagnosticUtil {
    private static String cal;
    private static String cam;
    private static String can;
    public static final String cao;
    public static final String cap;
    public static final String caq;
    public static final String car;
    public static final String cas;

    static {
        DiagnosticUtil.cao = Environment.getExternalStorageDirectory() + "/dji_logs";
        DiagnosticUtil.caq = DJILog.getRootDirectory();
    }

    public static boolean Kkkkkkkk(List list0) {
    }

    public static boolean Kkkkkkkkk(List list0) {
    }

    public static boolean Kkkkkkkkkk(List list0) {
    }

    public static List Kkkkkkkkkkk(List list0) {
    }

    public static String Ph() {
        if(DiagnosticUtil.cal == null) {
            File file0 = new File(Environment.getExternalStorageDirectory() + "/DJI/HMS");
            if(!file0.exists()) {
                file0.mkdirs();
            }
            DiagnosticUtil.cal = file0.getAbsolutePath();
        }
        return DiagnosticUtil.cal;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0) {
    }

    public static LogExportSelect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0, int v, List list0, List list1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, LogCmdReceiver logCmdReceiver0) {
    }

    public static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0, List list0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z, boolean z1) {
    }

    public static String cd(String s) {
    }

    public static String ce(String s) {
    }

    public static LogPushInfoRequest cf(String s) {
    }

    public static String cg(String s) {
        int v = s.indexOf("/DJI/");
        return v <= 0 ? s : s.substring(v);
    }

    private static long getAvailableInternalStorageInMb() {
    }

    public static long getAvailableStorageInMb() {
    }

    private static long getSDFreeSize() {
    }

    class com.dji.diagnostic.util.DiagnosticUtil.1 {
        static final int[] cat;
        static final int[] cau;

        static {
        }
    }

}

