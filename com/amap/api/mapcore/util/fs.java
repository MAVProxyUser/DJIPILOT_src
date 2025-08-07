package com.amap.api.mapcore.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;

public class fs {
    static class a implements FilenameFilter {
        @Override
        public boolean accept(File file0, String s) {
            return (s.startsWith("amap_resource")) && !s.endsWith("1_0_0.jar");
        }
    }

    public static int a;
    private static AssetManager b;
    private static Resources c;
    private static Resources d;
    private static boolean e;
    private static Context f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private static String k;
    private static String l;
    private static String m;
    private static String n;
    private static Resources.Theme o;
    private static Resources.Theme p;
    private static Field q;
    private static Field r;
    private static Activity s;

    static {
    }

    private static AssetManager a(String s) {
    }

    public static Resources a() {
    }

    private static Resources a(Context context0, AssetManager assetManager0) {
    }

    public static View a(Context context0, int v, ViewGroup viewGroup0) {
    }

    private static OutputStream a(InputStream inputStream0) throws IOException {
    }

    public static boolean a(Context context0) {
        try {
            fs.f = context0;
            File file0 = fs.b(fs.f);
            if(file0 != null) {
                fs.m = file0.getAbsolutePath() + "/";
            }
            fs.n = fs.m + fs.k;
            if(!fs.e) {
                return true;
            }
            if(!fs.c(context0)) {
                return false;
            }
            fs.b = fs.a(fs.n);
            fs.c = fs.a(context0, fs.b);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        return true;
    }

    private static File b(Context context0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String b() {
        return "1_0_0";
    }

    private static boolean b(InputStream inputStream0) throws IOException {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String c() {
    }

    private static boolean c(Context context0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String d() {
    }

    private static void d(Context context0) {
    }

    private static void e() {
    }
}

