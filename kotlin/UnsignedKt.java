package kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

public final class UnsignedKt {
    public static final long Kkkkkkkkkkkkkkkkkkkk(long v, long v1) {
    }

    public static final long Kkkkkkkkkkkkkkkkkkkkk(long v, long v1) {
    }

    public static final int Kkkkkkkkkkkkkkkkkkkkkk(long v, long v1) {
    }

    public static final long Ooooooo(double f) {
    }

    public static final int Oooooooo(double f) {
    }

    public static final String Wwwwwwwwwwwwwwwwww(long v, int v1) {
        if(v >= 0L) {
            String s = Long.toString(v, CharsKt.YV(v1));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.lang.Long.toString(this, checkRadix(radix))");
            return s;
        }
        long v2 = (v >>> 1) / ((long)v1) << 1;
        long v3 = v - v2 * ((long)v1);
        if(v3 >= ((long)v1)) {
            v3 -= (long)v1;
            ++v2;
        }
        String s1 = Long.toString(v2, CharsKt.YV(v1));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "java.lang.Long.toString(this, checkRadix(radix))");
        String s2 = Long.toString(v3, CharsKt.YV(v1));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s2, "java.lang.Long.toString(this, checkRadix(radix))");
        return s1 + s2;
    }

    public static final double XH(int v) {
    }

    public static final double bD(long v) {
    }

    public static final String bE(long v) {
    }

    public static final int dY(int v, int v1) {
        return Intrinsics.compare(v ^ 0x80000000, v1 ^ 0x80000000);
    }

    public static final int dZ(int v, int v1) {
    }

    public static final int ea(int v, int v1) {
    }
}

