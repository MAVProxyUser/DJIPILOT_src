package com.amap.api.services.a;

import android.content.Context;

public class be {
    static byte[] a;
    static byte[] b;
    private static byte[] c;
    private static byte[] d;
    private static int e;

    static {
        be.c = "FDF1F436161AEF5B".getBytes();
        be.d = "0102030405060708".getBytes();
        be.e = 6;
        be.a = null;
        be.b = null;
    }

    private static byte[] a(Context context0) {
        if(context0 == null) {
            return new byte[0];
        }
        byte[] arr_b = be.a;
        if(arr_b != null && arr_b.length > 0) {
            return arr_b;
        }
        be.a = bg.f(context0).getBytes();
        return be.a;
    }

    public static byte[] a(Context context0, byte[] arr_b) {
    }

    private static byte[] b(Context context0) {
    }

    public static byte[] b(Context context0, byte[] arr_b) {
        try {
            return bl.a(be.a(context0), arr_b, be.b(context0));
        }
        catch(Exception unused_ex) {
            return new byte[0];
        }
    }
}

