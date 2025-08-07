package kotlin.concurrent;

import kotlin.jvm.functions.Function0;

public final class ThreadsKt {
    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThreadLocal threadLocal0, Function0 function00) {
    }

    public static final Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, ClassLoader classLoader0, String s, int v, Function0 function00) {
    }

    public static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, ClassLoader classLoader0, String s, int v, Function0 function00, int v1, Object object0) {
        boolean z2 = (v1 & 1) == 0 ? z : true;
        boolean z3 = (v1 & 2) == 0 ? z1 : false;
        if((v1 & 4) != 0) {
            classLoader0 = (ClassLoader)0;
        }
        if((v1 & 8) != 0) {
            s = (String)0;
        }
        return (v1 & 16) == 0 ? ThreadsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z2, z3, classLoader0, s, v, function00) : ThreadsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z2, z3, classLoader0, s, -1, function00);
    }
}

