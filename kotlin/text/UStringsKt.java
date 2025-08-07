package kotlin.text;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

public final class UStringsKt {
    public static final byte Eg(String s) {
    }

    public static final short Eh(String s) {
    }

    public static final int Ei(String s) {
    }

    public static final long Ej(String s) {
    }

    public static final UByte Ek(String s) {
    }

    public static final UShort El(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$toUShortOrNull");
        return UStringsKt.O0(s, 10);
    }

    public static final UInt Em(String s) {
    }

    public static final ULong En(String s) {
    }

    public static final UShort O0(String s, int v) {
    }

    public static final UByte O00(String s, int v) {
    }

    public static final long O000(String s, int v) {
    }

    public static final int O0000(String s, int v) {
    }

    public static final short O00000(String s, int v) {
    }

    public static final byte O000000(String s, int v) {
    }

    public static final ULong OO00000000(String s, int v) {
    }

    public static final UInt OO000000000(String s, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$toUIntOrNull");
        CharsKt.YV(v);
        int v1 = s.length();
        if(v1 == 0) {
            return null;
        }
        int v2 = 0;
        int v3 = s.charAt(0);
        int v4 = 1;
        if(Intrinsics.compare(v3, 0x30) >= 0) {
            v4 = 0;
        }
        else if(v1 == 1 || v3 != 43) {
            return null;
        }
        int v5 = UInt.Xq(v);
        int v6 = 119304647;
        while(v4 < v1) {
            int v7 = CharsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s.charAt(v4), v);
            if(v7 < 0) {
                return null;
            }
            if(UnsignedKt.dY(v2, v6) > 0) {
                if(v6 == 119304647) {
                    v6 = UnsignedKt.dZ(-1, v5);
                    if(UnsignedKt.dY(v2, v6) <= 0) {
                        goto label_23;
                    }
                }
                return null;
            }
        label_23:
            int v8 = UInt.Xq(v2 * v5);
            int v9 = UInt.Xq(UInt.Xq(v7) + v8);
            if(UnsignedKt.dY(v9, v8) < 0) {
                return null;
            }
            ++v4;
            v2 = v9;
        }
        return UInt.Xr(v2);
    }

    public static final String Wwwwwwwwwwwwwww(long v, int v1) {
    }

    public static final String Wwwwwwwwwwwwwwwww(byte b, int v) {
        String s = Integer.toString(b & 0xFF, CharsKt.YV(v));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return s;
    }

    public static final String Wwwwwwwwwwwwwwwwwwwww(short v, int v1) {
    }

    public static final String eG(int v, int v1) {
    }
}

