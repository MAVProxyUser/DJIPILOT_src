package kotlin.collections;

import java.util.Collection;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

class UCollectionsKt___UCollectionsKt {
    public static final int Illllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sum");
        int v = 0;
        for(Object object0: iterable0) {
            v = UInt.Xq(v + UInt.Xq(((UShort)object0).eox() & 0xFFFF));
        }
        return v;
    }

    public static final int Illlllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sum");
        int v = 0;
        for(Object object0: iterable0) {
            v = UInt.Xq(v + UInt.Xq(((UByte)object0).eoi() & 0xFF));
        }
        return v;
    }

    public static final long Illllllll(Iterable iterable0) {
    }

    public static final int Illlllllll(Iterable iterable0) {
    }

    public static final short[] Kk(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$toUShortArray");
        short[] arr_v = UShortArray.XF(collection0.size());
        int v = 0;
        for(Object object0: collection0) {
            UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v, ((UShort)object0).eox());
            ++v;
        }
        return arr_v;
    }

    public static final long[] Kkk(Collection collection0) {
    }

    public static final int[] Kkkk(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$toUIntArray");
        int[] arr_v = UIntArray.Xu(collection0.size());
        int v = 0;
        for(Object object0: collection0) {
            UIntArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v, ((UInt)object0).eoo());
            ++v;
        }
        return arr_v;
    }

    public static final byte[] Kkkkk(Collection collection0) {
    }
}

