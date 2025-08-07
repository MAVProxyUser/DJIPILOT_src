package com.alibaba.sdk.android.oss.common.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class DateUtil {
    private static final String bnk;
    private static final String bnl;
    private static final String bnm;
    private static volatile long bnn;

    static {
    }

    public static void Kkkkkkkkkkkkkkkkkkkkkk(long v) {
        __monitor_enter(DateUtil.class);
        DateUtil.bnn = v - System.currentTimeMillis();
        __monitor_exit(DateUtil.class);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public static String formatIso8601Date(Date date0) {
    }

    public static String formatRfc822Date(Date date0) {
    }

    public static Date parseIso8601Date(String s) throws ParseException {
        try {
            return DateUtil.xJ().parse(s);
        }
        catch(ParseException unused_ex) {
            return DateUtil.xK().parse(s);
        }
    }

    public static Date parseRfc822Date(String s) throws ParseException {
        return DateUtil.xI().parse(s);
    }

    private static DateFormat xI() {
    }

    private static DateFormat xJ() {
    }

    private static DateFormat xK() {
        DateFormat dateFormat0 = new SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'", Locale.US);
        ((SimpleDateFormat)dateFormat0).setTimeZone(new SimpleTimeZone(0, "GMT"));
        return dateFormat0;
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static long xL() {
    }

    public static String xM() {
    }
}

