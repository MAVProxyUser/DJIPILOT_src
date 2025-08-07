package com.amap.api.services.a;

import android.text.TextUtils;
import java.util.HashMap;

public class bp {
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private String f;
        private String[] g;

        public a(String s, String s1, String s2) {
        }

        static String a(a bp$a0) {
        }

        public a a(String s) {
        }

        public a a(boolean z) {
        }

        public a a(String[] arr_s) {
        }

        public bp a() throws bf {
        }

        static String b(a bp$a0) {
        }

        static String c(a bp$a0) {
            return bp$a0.c;
        }

        static String d(a bp$a0) {
        }

        static boolean e(a bp$a0) {
        }

        static String f(a bp$a0) {
        }

        static String[] g(a bp$a0) {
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

    private bp() {
    }

    private bp(a bp$a0) {
    }

    bp(a bp$a0, com.amap.api.services.a.bp.1 bp$10) {
    }

    public static String a(String s) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("a1", bq.b(s));
        return ci.a(hashMap0);
    }

    private String a(String[] arr_s) {
    }

    public String a() {
    }

    public void a(boolean z) {
    }

    private String[] b(String s) {
    }

    public String b() {
    }

    public String c() {
    }

    public String d() {
        if((TextUtils.isEmpty(this.k)) && !TextUtils.isEmpty(this.f)) {
            this.k = bq.c(this.f);
        }
        if(TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public boolean e() {
        return this.c == 1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        if(object0 == this) {
            return true;
        }
        return this.getClass() != object0.getClass() ? false : this.hashCode() == ((bp)object0).hashCode();
    }

    public String[] f() {
    }

    public static String g() {
    }

    @Override
    public int hashCode() {
    }

    class com.amap.api.services.a.bp.1 {
    }

}

