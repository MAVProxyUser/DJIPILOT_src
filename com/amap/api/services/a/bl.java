package com.amap.api.services.a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;

public class bl {
    private static final char[] a;
    private static final byte[] b;

    static {
    }

    public static String a(String s) {
    }

    public static byte[] a(byte[] arr_b) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        KeyGenerator keyGenerator0 = KeyGenerator.getInstance("AES");
        if(keyGenerator0 == null) {
            return null;
        }
        keyGenerator0.init(0x100);
        byte[] arr_b1 = keyGenerator0.generateKey().getEncoded();
        PublicKey publicKey0 = bq.d();
        if(publicKey0 == null) {
            return null;
        }
        byte[] arr_b2 = bl.a(arr_b1, publicKey0);
        byte[] arr_b3 = bl.a(arr_b1, arr_b);
        byte[] arr_b4 = new byte[arr_b2.length + arr_b3.length];
        System.arraycopy(arr_b2, 0, arr_b4, 0, arr_b2.length);
        System.arraycopy(arr_b3, 0, arr_b4, arr_b2.length, arr_b3.length);
        return arr_b4;
    }

    static byte[] a(byte[] arr_b, Key key0) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
    }

    static byte[] a(byte[] arr_b, byte[] arr_b1) {
    }

    public static byte[] a(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws Exception {
    }

    public static String b(byte[] arr_b) {
    }

    public static byte[] b(String s) {
        int v9;
        int v7;
        int v5;
        int v4;
        int v3;
        int v2;
        int v1;
        if(s == null) {
            return new byte[0];
        }
        byte[] arr_b = bq.a(s);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(arr_b.length);
        for(int v = 0; v < arr_b.length; v = v5 + 1) {
            while(true) {
                v1 = v + 1;
                v2 = bl.b[arr_b[v]];
                if(v1 >= arr_b.length || v2 != -1) {
                    break;
                }
                v = v1;
            }
            if(v2 == -1) {
                break;
            }
            while(true) {
                v3 = v1 + 1;
                v4 = bl.b[arr_b[v1]];
                if(v3 >= arr_b.length || v4 != -1) {
                    break;
                }
                v1 = v3;
            }
            if(v4 == -1) {
                break;
            }
            byteArrayOutputStream0.write(v2 << 2 | (v4 & 0x30) >>> 4);
            while(true) {
                if(v3 == arr_b.length) {
                    return byteArrayOutputStream0.toByteArray();
                }
                v5 = v3 + 1;
                int v6 = arr_b[v3];
                if(v6 == 61) {
                    return byteArrayOutputStream0.toByteArray();
                }
                v7 = bl.b[v6];
                if(v5 >= arr_b.length || v7 != -1) {
                    break;
                }
                v3 = v5;
            }
            if(v7 == -1) {
                break;
            }
            byteArrayOutputStream0.write((v4 & 15) << 4 | (v7 & 60) >>> 2);
            while(true) {
                if(v5 == arr_b.length) {
                    return byteArrayOutputStream0.toByteArray();
                }
                int v8 = arr_b[v5];
                if(v8 == 61) {
                    return byteArrayOutputStream0.toByteArray();
                }
                v9 = bl.b[v8];
                if(v5 + 1 >= arr_b.length || v9 != -1) {
                    break;
                }
                ++v5;
            }
            if(v9 == -1) {
                break;
            }
            byteArrayOutputStream0.write(v9 | (v7 & 3) << 6);
        }
        return byteArrayOutputStream0.toByteArray();
    }

    private static byte[] b(byte[] arr_b, byte[] arr_b1) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
    }

    public static byte[] b(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws IllegalBlockSizeException, InvalidKeyException, BadPaddingException, NoSuchAlgorithmException, NoSuchPaddingException {
    }

    public static String c(byte[] arr_b) {
    }

    private static byte[] c(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
    }

    private static String d(byte[] arr_b) {
        StringBuffer stringBuffer0 = new StringBuffer();
        for(int v = 0; v < arr_b.length; v += 3) {
            int v1 = arr_b[v] & 0xFF;
            if(v + 1 == arr_b.length) {
                stringBuffer0.append(bl.a[v1 >>> 2]);
                stringBuffer0.append(bl.a[(v1 & 3) << 4]);
                stringBuffer0.append("==");
                return stringBuffer0.toString();
            }
            int v2 = arr_b[v + 1] & 0xFF;
            if(v + 2 == arr_b.length) {
                stringBuffer0.append(bl.a[v1 >>> 2]);
                stringBuffer0.append(bl.a[(v1 & 3) << 4 | (v2 & 0xF0) >>> 4]);
                stringBuffer0.append(bl.a[(v2 & 15) << 2]);
                stringBuffer0.append("=");
                return stringBuffer0.toString();
            }
            int v3 = arr_b[v + 2] & 0xFF;
            stringBuffer0.append(bl.a[v1 >>> 2]);
            stringBuffer0.append(bl.a[(v1 & 3) << 4 | (v2 & 0xF0) >>> 4]);
            stringBuffer0.append(bl.a[(v2 & 15) << 2 | (v3 & 0xC0) >>> 6]);
            stringBuffer0.append(bl.a[v3 & 0x3F]);
        }
        return stringBuffer0.toString();
    }

    private static byte[] d(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws Exception {
    }
}

