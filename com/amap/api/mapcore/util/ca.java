package com.amap.api.mapcore.util;

public interface ca {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class a extends Enum {
        public static final enum a a;
        public static final enum a b;
        public static final enum a c;
        public static final enum a d;
        public static final enum a e;
        private int f;
        private static final a[] g;

        static {
        }

        private a(String s, int v, int v1) {
            super(s, v);
            this.f = v1;
        }

        public static a valueOf(String s) {
            return (a)Enum.valueOf(a.class, s);
        }

        public static a[] values() {
        }
    }

    void a(long arg1, long arg2);

    void a(a arg1);

    void n();

    void o();

    void p();
}

