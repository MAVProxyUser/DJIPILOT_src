package com.dji.industry.pandora.utils;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.webkit.MimeTypeMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;

public class StringUtil {
    private static final String cbB;
    private static final String cbC;
    private static final Pattern csh;

    static {
    }

    public static String IIl(String s, String s1) {
    }

    public static String IIll(String s, String s1) {
    }

    public static String Kkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        if(arr_b == null) {
            return "";
        }
        int v = 0;
        while(v < arr_b.length) {
            switch(arr_b[v]) {
                case -1: 
                case 0: {
                    goto label_7;
                }
            }
            ++v;
            continue;
        label_7:
            arr_b = StringUtil.Wwwwwwwwwwwwwwwwwwwwwwww(arr_b, 0, v);
            break;
        }
        return StringUtil.getString(arr_b, "utf-8");
    }

    public static String Kkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    public static void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    public static String O000000000(String s, String s1) {
    }

    public static String O0000000000(String s, String s1) {
    }

    public static String Wwww(String s, int v) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
        if(v1 <= String.valueOf(v).trim().length()) {
            return String.valueOf(v);
        }
        return z ? String.format(Locale.US, "%0" + v1 + "d", v) : String.format(Locale.US, "%" + v1 + "d", v);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public static SpannableStringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, ClickableSpan clickableSpan0) {
    }

    public static SpannableStringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, ClickableSpan clickableSpan0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, String s) {
    }

    public static boolean aB(String s) {
        return TextUtils.isEmpty(s) ? false : StringUtil.csh.matcher(s).find();
    }

    public static String dC(String s) {
    }

    public static String dD(String s) {
    }

    public static String eb(String s) {
        return StringUtil.csh.matcher(s).replaceAll("");
    }

    public static String ec(String s) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(s.substring(s.lastIndexOf(46) + 1));
    }

    public static String ed(String s) {
    }

    public static String ee(String s) {
        String[] arr_s = s.split("/");
        return arr_s[arr_s.length - 1].substring(0, arr_s[arr_s.length - 1].lastIndexOf(46));
    }

    static String ef(String s) {
    }

    public static String eg(String s) {
    }

    public static byte[] eh(String s) {
        return s.getBytes(Charset.forName("UTF-8"));
    }

    public static String formatDate(Date date0) {
        return StringUtil.formatDate(date0, "yyyy-MM-dd");
    }

    public static String formatDate(Date date0, String s) {
    }

    public static String getDate() {
    }

    public static String getDateTime() {
    }

    private static String getString(byte[] arr_b, String s) {
        return new String(arr_b, Charset.forName(s));
    }

    public static boolean isEmpty(String s) {
    }

    public static String jm(int v) {
    }
}

