package com.amap.api.mapcore.util;

public class ew {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class a extends Enum {
        public static final enum a a;
        public static final enum a b;
        public static final enum a c;
        private static final a[] d;

        static {
        }

        private a(String s, int v) {
        }

        public static a valueOf(String s) {
        }

        public static a[] values() {
        }
    }

    class b {
        String a;
        c b;
        b c;
        b d;
        static final boolean e;
        final ew f;

        static {
        }

        b(ew ew0, c ew$c0) {
        }

        b a(int v, int v1, String s) {
        }

        void a(int v, int v1) {
        }

        boolean a() {
        }

        boolean a(String s) {
        }

        a b(int v, int v1) {
        }

        boolean b() {
        }
    }

    public static class c {
        public int a;
        public int b;
        public int c;
        public int d;

        c(int v, int v1, int v2, int v3) {
            this.a = v;
            this.b = v1;
            this.c = v2;
            this.d = v3;
        }

        @Override
        public String toString() {
        }
    }

    b a;

    public ew(int v, int v1) {
        this.a = new b(this, new c(0, 0, v, v1));
    }

    public int a() {
    }

    public c a(int v, int v1, String s) {
    }

    public boolean a(String s) {
    }

    public int b() {
    }

    class com.amap.api.mapcore.util.ew.1 {
        static final int[] a;

        static {
            com.amap.api.mapcore.util.ew.1.a = new int[a.values().length];
            try {
                com.amap.api.mapcore.util.ew.1.a[a.a.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amap.api.mapcore.util.ew.1.a[a.b.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amap.api.mapcore.util.ew.1.a[a.c.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

