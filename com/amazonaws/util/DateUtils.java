package com.amazonaws.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;

public class DateUtils {
    public static final String ALTERNATE_ISO8601_DATE_PATTERN;
    public static final String COMPRESSED_DATE_PATTERN;
    private static final TimeZone GMT_TIMEZONE;
    public static final String ISO8601_DATE_PATTERN;
    public static final String RFC822_DATE_PATTERN;
    private static final Map SDF_MAP;

    static {
    }

    static TimeZone access$000() {
        return DateUtils.GMT_TIMEZONE;
    }

    public static Date cloneDate(Date date0) {
    }

    public static String format(String s, Date date0) {
        return ((SimpleDateFormat)DateUtils.getSimpleDateFormat(s).get()).format(date0);
    }

    public static String formatISO8601Date(Date date0) {
        return DateUtils.format("yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'", date0);
    }

    public static String formatRFC822Date(Date date0) {
    }

    private static ThreadLocal getSimpleDateFormat(String s) {

        final class com.amazonaws.util.DateUtils.1 extends ThreadLocal {
            final String val$pattern;

            com.amazonaws.util.DateUtils.1(String s) {
            }

            @Override
            protected Object initialValue() {
            }

            protected SimpleDateFormat initialValue() {
            }
        }

    }

    public static long numberOfDaysSinceEpoch(long v) {
    }

    public static Date parse(String s, String s1) {
    }

    public static Date parseCompressedISO8601Date(String s) {
    }

    public static Date parseISO8601Date(String s) {
    }

    public static Date parseRFC822Date(String s) {
        return DateUtils.parse("EEE, dd MMM yyyy HH:mm:ss z", s);
    }
}

