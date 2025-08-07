package com.amap.api.mapcore.util;

public final class jv {
    static String a;
    static String b;
    static String c;
    static String d;
    public static String e;
    public static String f;
    public static int g;
    public static String h;
    public static String i;
    static boolean j;
    static boolean k;
    private static final String[] l;
    private static gm m;
    private static boolean n;
    private static boolean o;

    static {
    }

    public static String a() {
    }

    public static void a(Throwable throwable0, String s, String s1) {
    }

    public static boolean a(double f, double f1) {
    }

    public static String b() {
    }

    public static gm c() {
        try {
            if(jv.m == null) {
                jv.m = new a("loc", "4.9.0", "AMAP_Location_SDK_Android 4.9.0").a(jv.d()).a("4.9.0").a();
                return jv.m;
            }
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "CoreUtil", "getSDKInfo");
            return jv.m;
        }
        return jv.m;
    }

    private static String[] d() {
        return (String[])jv.l.clone();
    }
}

