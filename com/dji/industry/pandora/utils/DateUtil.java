package com.dji.industry.pandora.utils;

import com.dji.industry.pandora.R.string;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtil {
    public static final String DATE_FORMAT;
    private static final int DAY;
    private static final int crr;
    public static final String crs;
    private static final DateFormat crt;
    private static final DateFormat cru;
    private static final SimpleDateFormat crv;
    private static String[] crw;

    static {
    }

    public static int IIllll(String s, String s1) {
    }

    public static Date IIlllll(String s, String s1) throws ParseException {
    }

    public static Date IIllllll(String s, String s1) {
    }

    public static Calendar IIlllllll(String s, String s1) {
    }

    public static Date IIllllllll(String s, String s1) {
    }

    public static String Illlllllllllllllll(long v) {
    }

    public static String Illllllllllllllllll(long v) {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("MM月dd日 HH:mm");
        Date date0 = new Date(v * 1000L);
        simpleDateFormat0.format(date0);
        return simpleDateFormat0.format(date0);
    }

    public static String Illlllllllllllllllll(long v) {
    }

    public static String Illllllllllllllllllll(long v) {
    }

    public static String Illlllllllllllllllllll(long v) {
    }

    public static String Illllllllllllllllllllll(long v) {
    }

    public static int TM() {
    }

    public static String TN() {
        Calendar calendar0 = Calendar.getInstance();
        calendar0.setTime(new Date());
        return calendar0.get(1) + "-" + (calendar0.get(2) + 1) + "-" + calendar0.get(5) + "-" + calendar0.get(11) + ":" + calendar0.get(12) + ":" + calendar0.get(13);
    }

    public static String TO() {
    }

    public static String TP() {
    }

    public static String TQ() {
    }

    public static Date TR() {
        return new Date();
    }

    public static Calendar TS() {
    }

    public static int TT() {
    }

    public static int TU() {
    }

    public static int TV() {
    }

    public static int TW() {
    }

    public static Date TX() {
        Calendar calendar0 = DateUtil.TS();
        calendar0.set(5, 0);
        calendar0.set(11, 0);
        calendar0.set(12, 0);
        calendar0.set(13, 0);
        calendar0.set(14, 0);
        calendar0.set(2, calendar0.get(2) + 1);
        calendar0.set(14, -1);
        return calendar0.getTime();
    }

    public static Date TY() {
    }

    public static Date TZ() {
    }

    public static Date Ua() {
    }

    public static Date Ub() {
    }

    public static Long Uc() {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0, Date date1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0, Date date1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar calendar0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0, Date date1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar calendar0, String s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0, String s) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0, Date date1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0, Date date1, Date date2) {
    }

    public static Date dF(String s) {
        return DateUtil.IIllllllll(s, null);
    }

    public static Calendar dG(String s) {
        return DateUtil.IIlllllll(s, null);
    }

    public static String dH(String s) {
    }

    public static Date dI(String s) throws ParseException {
    }

    public static Date dJ(String s) throws ParseException {
        return DateUtil.crt.parse(s);
    }

    public static String formatDate(Date date0) {
    }

    private static Date jg(int v) {
    }

    public static String jh(int v) {
    }

    public static String ji(int v) {
        int v1 = v % 3600 / 60;
        StringBuilder stringBuilder0 = new StringBuilder();
        if(v / 3600 > 0) {
            stringBuilder0.append(v / 3600);
            stringBuilder0.append(AndUtil.iY(string.date_format_hour_en));
        }
        if(v1 > 0) {
            if(stringBuilder0.length() != 0) {
                stringBuilder0.append(' ');
            }
            stringBuilder0.append(v1);
            stringBuilder0.append(AndUtil.iY(string.date_format_minute_en));
        }
        if(stringBuilder0.length() == 0) {
            stringBuilder0.append(v % 60);
            stringBuilder0.append(AndUtil.iY(string.date_format_second_en));
            return stringBuilder0.toString();
        }
        if(v % 60 > 0) {
            stringBuilder0.append(' ');
            stringBuilder0.append(v % 60);
            stringBuilder0.append(AndUtil.iY(string.date_format_second_en));
        }
        return stringBuilder0.toString();
    }

    public static int[] jj(int v) {
        int[] arr_v = {v / 60 % 60, 0};
        if(v % 60 > 0) {
            ++arr_v[0];
        }
        arr_v[1] = v / 60 / 60;
        if(arr_v[0] == 60) {
            ++arr_v[1];
            arr_v[0] = 0;
        }
        return arr_v;
    }

    public static int[] jk(int v) {
    }

    public static int[] jl(int v) {
    }

    public static long millis() {
        return System.currentTimeMillis();
    }

    public static Date parseDate(String s) throws ParseException {
    }
}

