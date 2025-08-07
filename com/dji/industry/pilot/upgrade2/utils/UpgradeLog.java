package com.dji.industry.pilot.upgrade2.utils;

import dji.log.DJILog;

public class UpgradeLog {
    private static String PREFIX;
    private static boolean gCD;
    private static String gCE;
    private static String gCF;
    private static String gCG;

    static {
    }

    public static void LOGD(String s, String s1) {
    }

    public static void LOGE(String s, String s1) {
    }

    public static void Uuuuuuu(String s, String s1) {
    }

    public static void Uuuuuuuu(String s, String s1) {
        if(UpgradeLog.gCD) {
            DJILog.logWriteE(s, s + ": " + s1, UpgradeLog.gCF);
            return;
        }
        DJILog.e(s, UpgradeLog.gCG + s1, new Object[0]);
    }
}

