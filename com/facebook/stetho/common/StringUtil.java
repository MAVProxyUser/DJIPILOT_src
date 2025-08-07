package com.facebook.stetho.common;

public final class StringUtil {
    public static String removeAll(String s, char c) {
    }

    public static String removePrefix(String s, String s1) {
    }

    public static String removePrefix(String s, String s1, String s2) {
        return s == s2 ? StringUtil.removePrefix(s, s1) : s2;
    }
}

