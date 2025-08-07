package com.loc;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class ec {
    private static final char[] a;
    private static final byte[] b;
    private static final byte[] c;
    private static final IvParameterSpec d;

    static {
    }

    public static String a(String s) {
    }

    public static String a(String s, String s1) {
    }

    public static byte[] a(byte[] arr_b) throws Exception {
        PublicKey publicKey0 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(dp.a(new StringBuilder(new String(ec.b)).reverse().toString().getBytes())));
        Cipher cipher0 = Cipher.getInstance(u.c("WUlNBL0VDQi9PQUVQV0lUSFNIQS0xQU5ETUdGMVBBRERJTkc"));
        cipher0.init(1, publicKey0);
        return cipher0.doFinal(arr_b);
    }

    public static byte[] a(byte[] arr_b, String s) throws Exception {
    }

    private static SecretKeySpec b(String s) {
        if(s == null) {
            s = "";
        }
        StringBuffer stringBuffer0 = new StringBuffer(16);
        while(true) {
            stringBuffer0.append(s);
            if(stringBuffer0.length() >= 16) {
                break;
            }
            s = "0";
        }
        if(stringBuffer0.length() > 16) {
            stringBuffer0.setLength(16);
        }
        try {
            return new SecretKeySpec(stringBuffer0.toString().getBytes("UTF-8"), "AES");
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Encrypt", "createKey");
            return new SecretKeySpec(null, "AES");
        }
    }

    public static byte[] b(byte[] arr_b) {
    }

    public static byte[] b(byte[] arr_b, String s) {
        try {
            SecretKeySpec secretKeySpec0 = ec.b(s);
            IvParameterSpec ivParameterSpec0 = new IvParameterSpec(new byte[]{17, 0x20, 107, (byte)0x8E, -18, -61, 39, 59, -6, 0x71, 0x7A, 88, 11, 19, 90, -27});
            Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher0.init(1, secretKeySpec0, ivParameterSpec0);
            return cipher0.doFinal(arr_b);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Encrypt", "aesEncrypt");
            return null;
        }
    }

    public static byte[] c(byte[] arr_b, String s) {
    }
}

