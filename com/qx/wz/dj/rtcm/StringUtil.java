package com.qx.wz.dj.rtcm;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public final class StringUtil {
    public static final int INDEX_NOT_FOUND;
    public static final String TAG;

    public static byte[] Strings2Bytes(String[] arr_s) {
    }

    public static void checkNotBlank(String s) {
    }

    public static void checkNotBlank(String s, String s1) {
        if(!StringUtil.isBlank(s)) {
            return;
        }
        throw new IllegalArgumentException(s1);
    }

    private static byte[] getBytes(String s, Charset charset0) {
    }

    public static byte[] getBytes(char[] arr_c) {
    }

    private char[] getChars(byte[] arr_b) {
    }

    public static int getStringLength(String s) {
        try {
            return StringUtil.getStringLength(s, "GBK");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            return -1;
        }
    }

    public static int getStringLength(String s, String s1) throws UnsupportedEncodingException {
    }

    public static byte[] int2Bytes(int v, int v1) {
        byte[] arr_b = new byte[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_b[v1 - v2 - 1] = (byte)(v >> v2 * 8 & 0xFF);
        }
        return arr_b;
    }

    public static boolean isBlank(String s) {
        if(s != null) {
            int v = s.length();
            if(v != 0) {
                if("null".equalsIgnoreCase(s)) {
                    return true;
                }
                for(int v1 = 0; v1 < v; ++v1) {
                    if(!Character.isWhitespace(s.charAt(v1))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean isNotBlank(String s) {
    }

    public static boolean isNumeric(String s) {
    }

    public static String requireNotBlank(String s) {
        if(!StringUtil.isBlank(s)) {
            return s;
        }
        throw new IllegalArgumentException("Blank string");
    }

    public static String requireNotBlank(String s, String s1) {
    }

    public static String rmStringInNum(String s) {
    }

    public static String stripEnd(String s, String s1) {
    }

    public static byte[] toBytes(String s) {
    }

    public static String trimAllWhitespace(String s) {
    }
}

