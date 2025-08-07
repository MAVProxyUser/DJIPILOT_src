package com.loc;

import android.content.Context;
import android.os.Build.VERSION;

public final class p {
    static final class a {
        static p a;

        static {
        }
    }

    static final class b {
        protected boolean a;
        private int b;
        private final boolean c;
        private boolean d;

        private b() {
        }

        b(byte b) {
        }

        public final void a(Context context0) {
        }

        public final void a(boolean z) {
        }

        public final boolean a() {
            if(!this.d) {
                int v = Build.VERSION.SDK_INT < 28 ? 0 : 1;
                return (this.a) && (this.b > 0 ? this.b : 28) < 28 ? false : v != 0;
            }
            return true;
        }

        public final void b(boolean z) {
        }
    }

    private volatile b a;
    private al b;

    public static p a() {
        return a.a;
    }

    public static String a(String s) {
    }

    public final void a(Context context0) {
    }

    final void a(Context context0, boolean z) {
    }

    public final void a(boolean z) {
    }

    public static boolean b() {
    }

    public final void b(Context context0) {
    }

    public final boolean b(boolean z) {
    }
}

