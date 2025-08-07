package com.amap.api.mapcore.util;

public class gm {
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private String f;
        private String[] g;

        public a(String s, String s1, String s2) {
            this.e = true;
            this.f = "standard";
            this.g = null;
            this.a = s1;
            this.b = s1;
            this.d = s2;
            this.c = s;
        }

        static String a(a gm$a0) {
        }

        public a a(String s) {
        }

        public a a(String[] arr_s) {
        }

        public gm a() throws gb {
        }

        static String b(a gm$a0) {
        }

        static String c(a gm$a0) {
            return gm$a0.c;
        }

        static String d(a gm$a0) {
        }

        static boolean e(a gm$a0) {
        }

        static String f(a gm$a0) {
        }

        static String[] g(a gm$a0) {
        }
    }

    private String a;
    private String b;
    private int c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String[] l;

    private gm() {
    }

    private gm(a gm$a0) {
    }

    gm(a gm$a0, com.amap.api.mapcore.util.gm.1 gm$10) {
        this(gm$a0);
    }

    public static String a(String s) {
    }

    private String a(String[] arr_s) {
        StringBuilder stringBuilder0;
        if(arr_s == null) {
            return null;
        }
        try {
            stringBuilder0 = new StringBuilder();
            for(int v = 0; v < arr_s.length; ++v) {
                stringBuilder0.append(arr_s[v]);
                stringBuilder0.append(";");
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        return stringBuilder0.toString();
    }

    public String a() {
    }

    public void a(boolean z) {
        this.c = z;
    }

    private String[] b(String s) {
    }

    public String b() {
    }

    public String c() {
    }

    public String d() {
    }

    public String e() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public boolean f() {
    }

    public String[] g() {
    }

    public static String h() {
    }

    @Override
    public int hashCode() {
    }

    class com.amap.api.mapcore.util.gm.1 {
    }

}

