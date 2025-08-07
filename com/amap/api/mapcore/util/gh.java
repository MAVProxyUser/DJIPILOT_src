package com.amap.api.mapcore.util;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class gh {
    private static final char[] a;
    private static final byte[] b;

    static {
    }

    public static String a(String s) {
    }

    public static byte[] a(byte[] arr_b) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
    }

    static byte[] a(byte[] arr_b, Key key0) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
    }

    static byte[] a(byte[] arr_b, byte[] arr_b1) {
    }

    public static byte[] a(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws Exception {
    }

    public static String b(byte[] arr_b) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static byte[] b(String s) {
    }

    private static byte[] b(byte[] arr_b, byte[] arr_b1) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        return gh.c(arr_b, arr_b1, gn.c());
    }

    public static byte[] b(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws IllegalBlockSizeException, InvalidKeyException, BadPaddingException, NoSuchAlgorithmException, NoSuchPaddingException {
    }

    public static String c(byte[] arr_b) {
    }

    private static byte[] c(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
    }

    private static String d(byte[] arr_b) {
    }

    private static byte[] d(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws Exception {
        IvParameterSpec ivParameterSpec0 = new IvParameterSpec(arr_b2);
        SecretKeySpec secretKeySpec0 = new SecretKeySpec(arr_b, "AES");
        Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher0.init(2, secretKeySpec0, ivParameterSpec0);
        return cipher0.doFinal(arr_b1);
    }
}

