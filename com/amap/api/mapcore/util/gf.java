package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class gf {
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

        a(com.amap.api.mapcore.util.gf.1 gf$10) {
        }
    }

    public static String a() {
    }

    public static String a(Context context0) {
        try {
            a gf$a0 = new a(null);
            gf$a0.d = gc.c(context0);
            gf$a0.i = gc.d(context0);
            return gf.a(context0, gf$a0);
        }
        catch(Throwable throwable0) {
            ha.a(throwable0, "CI", "IX");
            return null;
        }
    }

    private static String a(Context context0, a gf$a0) {
    }

    public static String a(Context context0, String s, String s1) {
    }

    public static String a(Context context0, boolean z) {
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, String s) {
        if(!TextUtils.isEmpty(s)) {
            int v = s.getBytes().length > 0xFF ? -1 : ((byte)s.getBytes().length);
            gn.a(byteArrayOutputStream0, ((byte)v), gn.a(s));
            return;
        }
        gn.a(byteArrayOutputStream0, 0, new byte[0]);
    }

    private static byte[] a(Context context0, ByteArrayOutputStream byteArrayOutputStream0) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
    }

    public static byte[] a(Context context0, boolean z, boolean z1) {
        try {
            return gf.b(context0, gf.b(context0, z, z1));
        }
        catch(Throwable throwable0) {
            ha.a(throwable0, "CI", "gz");
            return null;
        }
    }

    public static byte[] a(Context context0, byte[] arr_b) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
    }

    private static a b(Context context0, boolean z, boolean z1) {
        a gf$a0 = new a(null);
        gf$a0.a = gg.w(context0);
        gf$a0.b = gg.n(context0);
        String s = gg.i(context0);
        if(s == null) {
            s = "";
        }
        gf$a0.c = s;
        gf$a0.d = gc.c(context0);
        gf$a0.e = Build.MODEL;
        gf$a0.f = Build.MANUFACTURER;
        gf$a0.g = Build.DEVICE;
        gf$a0.h = gc.b(context0);
        gf$a0.i = gc.d(context0);
        gf$a0.j = "33";
        gf$a0.k = gg.y(context0);
        gf$a0.l = gg.u(context0);
        gf$a0.m = gg.r(context0) + "";
        gf$a0.n = gg.q(context0) + "";
        gf$a0.o = gg.A(context0);
        gf$a0.p = gg.p(context0);
        gf$a0.q = z ? "" : gg.m(context0);
        gf$a0.r = z ? "" : gg.l(context0);
        if(z) {
            gf$a0.s = "";
            gf$a0.t = "";
        }
        else {
            String[] arr_s = gg.o(context0);
            gf$a0.s = arr_s[0];
            gf$a0.t = arr_s[1];
        }
        gf$a0.w = gg.a();
        String s1 = gg.b(context0);
        gf$a0.x = TextUtils.isEmpty(s1) ? "" : s1;
        gf$a0.y = "aid=" + gg.k(context0);
        if((z1) && (gy.e) || (gy.f)) {
            String s2 = gg.h(context0);
            if(!TextUtils.isEmpty(s2)) {
                gf$a0.y = gf$a0.y + "|oaid=" + s2;
            }
        }
        String s3 = gg.a(context0, ",", true);
        if(!TextUtils.isEmpty(s3)) {
            gf$a0.y = gf$a0.y + "|multiImeis=" + s3;
        }
        String s4 = gg.x(context0);
        if(!TextUtils.isEmpty(s4)) {
            gf$a0.y = gf$a0.y + "|meid=" + s4;
        }
        gf$a0.y = gf$a0.y + "|serial=" + gg.j(context0);
        String s5 = gg.a(context0);
        if(!TextUtils.isEmpty(s5)) {
            gf$a0.y = gf$a0.y + "|adiuExtras=" + s5;
        }
        gf$a0.y = gf$a0.y + "|storage=" + gg.d() + "|ram=" + gg.z(context0) + "|arch=" + "aarch64";
        return gf$a0;
    }

    public static String b(Context context0) {
    }

    private static byte[] b(Context context0, a gf$a0) {
    }

    public static byte[] b(Context context0, byte[] arr_b) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
    }

    class com.amap.api.mapcore.util.gf.1 {
    }

}

