package com.amap.api.services.a;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class bo {
    public static String a(String s) {
    }

    public static String a(byte[] arr_b) {
        return bq.e(bo.b(arr_b));
    }

    public static byte[] a(byte[] arr_b, String s) {
    }

    public static String b(String s) {
    }

    private static byte[] b(byte[] arr_b) {
    }

    public static byte[] c(String s) {
        try {
            return bo.e(s);
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "MD5", "gmb");
            return new byte[0];
        }
    }

    private static byte[] d(String s) {
    }

    private static byte[] e(String s) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if(s == null) {
            return null;
        }
        MessageDigest messageDigest0 = MessageDigest.getInstance("MD5");
        messageDigest0.update(bq.a(s));
        return messageDigest0.digest();
    }
}

