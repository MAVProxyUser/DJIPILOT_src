package com.alibaba.sdk.android.oss.common.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

public class BinaryUtil {
    public static String Llllll(String s) {
        String s1;
        FileInputStream fileInputStream0;
        try {
            fileInputStream0 = new FileInputStream(s);
        }
        catch(Exception unused_ex) {
            fileInputStream0 = null;
            goto label_17;
        }
        catch(Throwable throwable0) {
            fileInputStream0 = null;
            goto label_23;
        }
        try {
            byte[] arr_b = new byte[0x400];
            MessageDigest messageDigest0 = MessageDigest.getInstance("SHA-1");
            int v = 0;
            while(v != -1) {
                v = fileInputStream0.read(arr_b);
                if(v <= 0) {
                    continue;
                }
                messageDigest0.update(arr_b, 0, v);
            }
            s1 = BinaryUtil.Wwwwwwwwwwwwwwwwwwwwww(messageDigest0.digest());
            goto label_26;
        }
        catch(Exception unused_ex) {
        label_17:
            if(fileInputStream0 != null) {
                try {
                    fileInputStream0.close();
                }
                catch(Exception unused_ex) {
                }
            }
            return null;
        }
        catch(Throwable throwable0) {
        }
    label_23:
        if(fileInputStream0 != null) {
            try {
                fileInputStream0.close();
            }
            catch(Exception unused_ex) {
            }
        }
        throw throwable0;
        try {
        label_26:
            fileInputStream0.close();
        }
        catch(Exception unused_ex) {
        }
        return s1;
    }

    public static String Lllllll(String s) throws IOException {
    }

    public static String Llllllll(String s) throws IOException {
    }

    public static byte[] Lllllllll(String s) throws IOException {
    }

    public static byte[] Llllllllll(String s) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
        String s = "";
        for(int v = 0; v < arr_b.length; ++v) {
            s = s + Integer.toString((arr_b[v] & 0xFF) + 0x100, 16).substring(1);
        }
        return s.toLowerCase();
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public static String toBase64String(byte[] arr_b) {
    }
}

