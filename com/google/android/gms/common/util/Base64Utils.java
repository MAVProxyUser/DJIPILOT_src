package com.google.android.gms.common.util;

import android.util.Base64;

public final class Base64Utils {
    public static byte[] decode(String s) {
    }

    public static byte[] decodeUrlSafe(String s) {
    }

    public static byte[] decodeUrlSafeNoPadding(String s) {
    }

    public static String encode(byte[] arr_b) {
        return arr_b == null ? null : Base64.encodeToString(arr_b, 0);
    }

    public static String encodeUrlSafe(byte[] arr_b) {
        return arr_b == null ? null : Base64.encodeToString(arr_b, 10);
    }

    public static String encodeUrlSafeNoPadding(byte[] arr_b) {
    }
}

