package kotlin.collections.unsigned;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

class UArraysKt___UArraysJvmKt {
    public static final List B(byte[] arr_b) {
    }

    public static final List Illllllllllllllllllll(long[] arr_v) {
    }

    private static final byte Illlllllllllllllllllll(byte[] arr_b, int v) {
        return UByteArray.Kk(arr_b, v);
    }

    public static final List Illllllllllllllllllllllll(short[] arr_v) {
    }

    public static final List OO0000(int[] arr_v) {
    }

    private static final int Wwwwwwwwwww(int[] arr_v, int v) {
    }

    private static final short Wwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = UIntArray.Kkkkkk(arr_v);
        }
        return UArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v, v1, v2);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$binarySearch");
        AbstractList.nwg.IIlllllll(v1, v2, UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v));
        int v3 = v2 - 1;
        while(v1 <= v3) {
            int v4 = v1 + v3 >>> 1;
            int v5 = UnsignedKt.dY(arr_v[v4], v & 0xFFFF);
            if(v5 < 0) {
                v1 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v3 = v4 - 1;
                continue;
            }
            return v4;
        }
        return -(v1 + 1);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
        }
        return UArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v, v1, v2);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function1 function10) {
        BigInteger bigInteger0 = BigInteger.valueOf(0L);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigInteger0, "BigInteger.valueOf(this.toLong())");
        for(int v = 0; v < arr_b.length; ++v) {
            bigInteger0 = bigInteger0.add(((BigInteger)function10.invoke(UByte.Kkkkk(arr_b[v]))));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigInteger0, "this.add(other)");
        }
        return bigInteger0;
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function1 function10) {
        BigDecimal bigDecimal0 = BigDecimal.valueOf(0L);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigDecimal0, "BigDecimal.valueOf(this.toLong())");
        for(int v = 0; v < arr_v.length; ++v) {
            bigDecimal0 = bigDecimal0.add(((BigDecimal)function10.invoke(ULong.bs(arr_v[v]))));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigDecimal0, "this.add(other)");
        }
        return bigDecimal0;
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function1 function10) {
    }
}

