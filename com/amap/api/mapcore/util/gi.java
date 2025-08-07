package com.amap.api.mapcore.util;

import android.content.Context;

public class gi {
    static class a {
        static gi a;

        static {
        }
    }

    static class b {
        protected boolean a;
        private int b;
        private final boolean c;
        private boolean d;

        private b() {
        }

        b(com.amap.api.mapcore.util.gi.1 gi$10) {
        }

        public void a(Context context0) {
        }

        public void a(boolean z) {
            this.a = z;
        }

        public boolean a() {
            return (this.d) || (this.e());
        }

        private int b() {
        }

        public void b(boolean z) {
        }

        private boolean c() {
        }

        private boolean d() {
        }

        private boolean e() {
        }
    }

    private volatile b a;
    private hr b;

    public gi() {
        this.a = new b(null);
        this.b = new hr("HttpsDecisionUtil");
    }

    public static gi a() {
    }

    public static String a(String s) {
    }

    public void a(Context context0) {
        if(this.a == null) {
            this.a = new b(null);
        }
        this.a.a(this.c(context0));
        this.a.a(context0);
    }

    void a(Context context0, boolean z) {
        if(this.a == null) {
            this.a = new b(null);
        }
        this.b(context0, z);
        this.a.a(z);
    }

    public void a(boolean z) {
    }

    private void b(Context context0, boolean z) {
    }

    public void b(Context context0) {
    }

    public boolean b() {
    }

    public boolean b(boolean z) {
    }

    public static boolean c() {
    }

    private boolean c(Context context0) {
        return this.b.b(context0, "isTargetRequired", true);
    }

    private void d(Context context0) {
    }

    class com.amap.api.mapcore.util.gi.1 {
    }

}

