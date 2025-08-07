package kotlin.sequences;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

class USequencesKt___USequencesKt {
    public static final int Illlllllllllllllllllllllll(Sequence sequence0) {
    }

    public static final int Illllllllllllllllllllllllll(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$sum");
        int v = 0;
        for(Object object0: sequence0) {
            v = UInt.Xq(v + UInt.Xq(((UByte)object0).eoi() & 0xFF));
        }
        return v;
    }

    public static final long Illlllllllllllllllllllllllll(Sequence sequence0) {
    }

    public static final int Illllllllllllllllllllllllllll(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$sum");
        int v = 0;
        for(Object object0: sequence0) {
            v = UInt.Xq(v + ((UInt)object0).eoo());
        }
        return v;
    }
}

