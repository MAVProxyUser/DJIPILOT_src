package dji.dbox.upgrade.p4.constants;

import dji.log.DJILogHelper;

public class DJIUpConstants {
    public static String appVersion;
    private static final boolean bVd;
    public static final String iWm;
    public static final String iWn;
    public static final String iWo;
    public static final String iWp;
    public static String iWq;
    public static final Object iWr;
    public static final String iWs;
    public static final String iWt;
    public static final String iWu;
    public static String iWv;
    public static boolean iWw;
    public static boolean iWx;
    public static boolean iWy;
    public static String userToken;

    static {
    }

    public static void Ccccccccc(String s, String s1) {
        DJIUpConstants.userToken = s;
        DJIUpConstants.iWv = s1;
    }

    public static void Cccccccccc(String s, String s1) {
    }

    public static void Ccccccccccc(String s, String s1) {
    }

    public static void LOGD(String s, String s1) {
    }

    public static void LOGE(String s, String s1) {
    }

    public static void Uuuuuuu(String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2) {
    }

    public static String getFileName() {
        return DJILogHelper.getInstance().getLogParentDir() + "UP_NEW_ALL" + "/" + DJILogHelper.getInstance().getLogName();
    }

    public static boolean isLogin() {
    }

    public static void print(String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        StackTraceElement[] arr_stackTraceElement = Thread.currentThread().getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v];
            stringBuilder0.append("\tat ");
            stringBuilder0.append(stackTraceElement0.toString());
            stringBuilder0.append("\n");
        }
        DJIUpConstants.LOGD(s, stringBuilder0.toString());
    }

    public static void th(String s) {
    }
}

