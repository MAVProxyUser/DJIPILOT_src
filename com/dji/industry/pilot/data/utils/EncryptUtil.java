package com.dji.industry.pilot.data.utils;

import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Base64;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class EncryptUtil {
    private static final String ANDROID_KEY_STORE;
    private static final String ENCODING;
    private static final String TAG;
    public static final String cUA;
    public static final String cUB;
    public static final String cUC;
    private static final String cUu;
    private static final String cUv;
    private static final String cUw;
    private static final String cUx;
    private static final String cUy;
    public static final String cUz;

    static {
    }

    public static String Kkkkkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    public static String OO0(String s, String s1) throws Exception {
    }

    public static String OO00(String s, String s1) throws Exception {
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        byte[] arr_b = s.getBytes("UTF-8");
        byte[] arr_b1 = s1.getBytes("UTF-8");
        SecretKeySpec secretKeySpec0 = new SecretKeySpec(arr_b1, "AES");
        Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher0.init(1, secretKeySpec0, new IvParameterSpec(arr_b1));
        return Base64.encodeToString(cipher0.doFinal(arr_b), 0).replace("\n", "");
    }

    public static String OO000(String s, String s1) {
    }

    public static String OO0000(String s, String s1) {
    }

    public static String OO00000(String s, String s1) {
    }

    public static String OO000000(String s, String s1) {
        return EncryptUtil.Wwwwwwwwwwwwwwww(s, s1, "HmacSHA1");
    }

    public static String OO0000000(String s, String s1) {
    }

    public static String QQOOOOOOOO(String s, String s1) {
    }

    public static String QQOOOOOOOOO(String s, String s1) {
    }

    public static String Wwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s) {
    }

    private static KeyPair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyStore keyStore0, String s) {
    }

    public static String decrypt(String s) {
    }

    public static String encrypt(String s) {
    }

    public static String fA(String s) {
    }

    public static String fv(String s) {
    }

    public static String fw(String s) {
    }

    private static Cipher fx(String s) {
        try {
            return Build.VERSION.SDK_INT >= 23 ? Cipher.getInstance(s, "AndroidKeyStoreBCWorkaround") : Cipher.getInstance(s, "AndroidOpenSSL");
        }
        catch(Exception exception0) {
            throw new RuntimeException("getCipher: Failed to get an instance of Cipher", exception0);
        }
    }

    public static String fy(String s) {
    }

    public static String fz(String s) {
        return EncryptUtil.QQOOOOOOOO(s, ServiceConfig.getSecretKey128());
    }

    public static PrivateKey getPrivateKey(String s) {
    }

    public static PublicKey getPublicKey(String s) {
    }

    private static String toHexString(byte[] arr_b) {
    }
}

