package org.apache.commons.net.ntp;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

public class TimeStamp implements Serializable, Comparable {
    public static final String NTP_DATE_FORMAT;
    protected static final long msb0baseTime;
    protected static final long msb1baseTime;
    private final long ntpTime;
    private static final long serialVersionUID;
    private DateFormat simpleFormatter;
    private DateFormat utcFormatter;

    public TimeStamp(long v) {
    }

    public TimeStamp(String s) throws NumberFormatException {
    }

    public TimeStamp(Date date0) {
    }

    private static void appendHexString(StringBuilder stringBuilder0, long v) {
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((TimeStamp)object0));
    }

    public int compareTo(TimeStamp timeStamp0) {
    }

    protected static long decodeNtpHexString(String s) throws NumberFormatException {
        if(s != null) {
            int v = s.indexOf(46);
            if(v == -1) {
                return s.length() == 0 ? 0L : Long.parseLong(s, 16) << 0x20;
            }
            return Long.parseLong(s.substring(0, v), 16) << 0x20 | Long.parseLong(s.substring(v + 1), 16);
        }
        throw new NumberFormatException("null");
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static TimeStamp getCurrentTime() {
    }

    public Date getDate() {
    }

    public long getFraction() {
    }

    public static TimeStamp getNtpTime(long v) {
    }

    public long getSeconds() {
    }

    public static long getTime(long v) {
    }

    public long getTime() {
    }

    @Override
    public int hashCode() {
    }

    public long ntpValue() {
    }

    public static TimeStamp parseNtpString(String s) throws NumberFormatException {
        return new TimeStamp(TimeStamp.decodeNtpHexString(s));
    }

    public String toDateString() {
    }

    protected static long toNtpTime(long v) {
    }

    public static String toString(long v) {
    }

    @Override
    public String toString() {
    }

    public String toUTCString() {
    }
}

