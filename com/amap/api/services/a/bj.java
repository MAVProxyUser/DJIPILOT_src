package com.amap.api.services.a;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class bj {
    static class a {
        String a;
        String b;
        String c;
        String d;
        String e;
        String f;
        String g;
        String h;
        String i;
        String j;
        String k;
        String l;
        String m;
        String n;
        String o;
        String p;
        String q;
        String r;
        String s;
        String t;
        String u;
        String v;
        String w;
        String x;
        String y;

        private a() {
        }

        a(com.amap.api.services.a.bj.1 bj$10) {
        }
    }

    public static String a() {
    }

    public static String a(Context context0) {
    }

    private static String a(Context context0, a bj$a0) {
    }

    public static String a(Context context0, String s, String s1) {
    }

    public static String a(Context context0, boolean z) {
        try {
            return bj.a(context0, bj.b(context0, false, z));
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "CI", "gCXi");
            return null;
        }
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, String s) {
    }

    private static byte[] a(Context context0, ByteArrayOutputStream byteArrayOutputStream0) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
    }

    public static byte[] a(Context context0, boolean z, boolean z1) {
    }

    public static byte[] a(Context context0, byte[] arr_b) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
    }

    private static a b(Context context0, boolean z, boolean z1) {
    }

    private static byte[] b(Context context0, a bj$a0) {
        byte[] arr_b;
        ByteArrayOutputStream byteArrayOutputStream0;
        try {
            byteArrayOutputStream0 = new ByteArrayOutputStream();
        }
        catch(Throwable throwable0) {
            byteArrayOutputStream0 = null;
            goto label_34;
        }
        try {
            bj.a(byteArrayOutputStream0, bj$a0.a);
            bj.a(byteArrayOutputStream0, bj$a0.b);
            bj.a(byteArrayOutputStream0, bj$a0.c);
            bj.a(byteArrayOutputStream0, bj$a0.d);
            bj.a(byteArrayOutputStream0, bj$a0.e);
            bj.a(byteArrayOutputStream0, bj$a0.f);
            bj.a(byteArrayOutputStream0, bj$a0.g);
            bj.a(byteArrayOutputStream0, bj$a0.h);
            bj.a(byteArrayOutputStream0, bj$a0.i);
            bj.a(byteArrayOutputStream0, bj$a0.j);
            bj.a(byteArrayOutputStream0, bj$a0.k);
            bj.a(byteArrayOutputStream0, bj$a0.l);
            bj.a(byteArrayOutputStream0, bj$a0.m);
            bj.a(byteArrayOutputStream0, bj$a0.n);
            bj.a(byteArrayOutputStream0, bj$a0.o);
            bj.a(byteArrayOutputStream0, bj$a0.p);
            bj.a(byteArrayOutputStream0, bj$a0.q);
            bj.a(byteArrayOutputStream0, bj$a0.r);
            bj.a(byteArrayOutputStream0, bj$a0.s);
            bj.a(byteArrayOutputStream0, bj$a0.t);
            bj.a(byteArrayOutputStream0, bj$a0.u);
            bj.a(byteArrayOutputStream0, bj$a0.v);
            bj.a(byteArrayOutputStream0, bj$a0.w);
            bj.a(byteArrayOutputStream0, bj$a0.x);
            bj.a(byteArrayOutputStream0, bj$a0.y);
            arr_b = bj.a(context0, byteArrayOutputStream0);
            goto label_53;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_34:
            cc.a(throwable0, "CI", "gzx");
        }
        catch(Throwable throwable1) {
            if(byteArrayOutputStream0 != null) {
                try {
                    byteArrayOutputStream0.close();
                }
                catch(Throwable throwable2) {
                    throwable2.printStackTrace();
                }
            }
            throw throwable1;
        }
        if(byteArrayOutputStream0 != null) {
            try {
                byteArrayOutputStream0.close();
            }
            catch(Throwable throwable3) {
                throwable3.printStackTrace();
            }
            return null;
        }
        return null;
        try {
        label_53:
            byteArrayOutputStream0.close();
        }
        catch(Throwable throwable4) {
            throwable4.printStackTrace();
        }
        return arr_b;
    }

    public static byte[] b(Context context0, byte[] arr_b) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
    }

    class com.amap.api.services.a.bj.1 {
    }

}

