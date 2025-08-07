package com.loc;

import android.text.TextUtils;
import java.util.HashMap;

public class t {
    public static final class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private String f;
        private String[] g;

        public a(String s, String s1, String s2) {
        }

        static String a(a t$a0) {
        }

        public final a a(String s) {
        }

        public final a a(String[] arr_s) {
        }

        public final t a() throws j {
        }

        static String b(a t$a0) {
        }

        static String c(a t$a0) {
        }

        static String d(a t$a0) {
        }

        static boolean e(a t$a0) {
        }

        static String f(a t$a0) {
        }

        static String[] g(a t$a0) {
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

    private t() {
        this.c = 1;
        this.l = null;
    }

    private t(a t$a0) {
    }

    t(a t$a0, byte b) {
    }

    public static String a(String s) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("a1", u.b(s));
        return af.a(hashMap0);
    }

    private static String a(String[] arr_s) {
    }

    public final String a() {
        if((TextUtils.isEmpty(this.j)) && !TextUtils.isEmpty(this.a)) {
            this.j = u.c(this.a);
        }
        return this.j;
    }

    public final void a(boolean z) {
    }

    private static String[] b(String s) {
    }

    public final String b() {
    }

    public final String c() {
        if((TextUtils.isEmpty(this.h)) && !TextUtils.isEmpty(this.b)) {
            this.h = u.c(this.b);
        }
        return this.h;
    }

    public final String d() {
    }

    public final boolean e() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final String[] f() {
    }

    public static String g() {
    }

    @Override
    public int hashCode() {
        x x0 = new x();
        x0.a(this.j).a(this.g).a(this.h).a(this.l);
        return x0.a();
    }
}

