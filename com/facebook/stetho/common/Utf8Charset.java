package com.facebook.stetho.common;

import java.nio.charset.Charset;

public class Utf8Charset {
    public static final Charset INSTANCE;
    public static final String NAME;

    static {
    }

    public static String decodeUTF8(byte[] arr_b) {
        return new String(arr_b, Utf8Charset.INSTANCE);
    }

    public static byte[] encodeUTF8(String s) {
    }
}

