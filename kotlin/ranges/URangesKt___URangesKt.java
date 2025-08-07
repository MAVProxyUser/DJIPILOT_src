package kotlin.ranges;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

class URangesKt___URangesKt {
    public static final long Kkkk(long v, long v1) {
    }

    public static final long Kkkkk(long v, long v1) {
    }

    public static final ULongRange Kkkkkk(long v, long v1) {
        return UnsignedKt.Kkkkkkkkkkkkkkkkkkkkkk(v1, 0L) > 0 ? new ULongRange(v, ULong.br(v1 - ULong.br(1L)), null) : ULongRange.nAv.esA();
    }

    public static final ULongProgression Kkkkkkk(long v, long v1) {
    }

    public static final int O00(int v, int v1, int v2) {
    }

    public static final short Wwwwwww(short v, short v1) {
    }

    public static final byte Wwwwwwww(byte b, byte b1) {
    }

    public static final short Wwwwwwww(short v, short v1) {
    }

    public static final byte Wwwwwwwww(byte b, byte b1) {
    }

    public static final UIntRange Wwwwwwwww(short v, short v1) {
    }

    public static final UIntProgression Wwwwwwwwww(short v, short v1) {
    }

    public static final UIntRange Wwwwwwwwww(byte b, byte b1) {
        return Intrinsics.compare(b1 & 0xFF, 0) > 0 ? new UIntRange(UInt.Xq(b & 0xFF), UInt.Xq(UInt.Xq(b1 & 0xFF) - 1), null) : UIntRange.nAs.esu();
    }

    public static final UIntProgression Wwwwwwwwwww(byte b, byte b1) {
        return UIntProgression.nAq.O000(UInt.Xq(b & 0xFF), UInt.Xq(b1 & 0xFF), -1);
    }

    public static final long Wwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
    }

    public static final short Wwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, short v2) {
    }

    public static final byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, byte b1, byte b2) {
        if(Intrinsics.compare(b1 & 0xFF, b2 & 0xFF) <= 0) {
            if(Intrinsics.compare(b & 0xFF, b1 & 0xFF) < 0) {
                return b1;
            }
            return Intrinsics.compare(b & 0xFF, b2 & 0xFF) <= 0 ? b : b2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + UByte.Kkkkkkk(b2) + " is less than minimum " + UByte.Kkkkkkk(b1) + '.');
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ClosedRange closedRange0) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ClosedRange closedRange0) {
    }

    private static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0) {
    }

    public static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0, Random random0) {
    }

    private static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0) {
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0, Random random0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0, Random random0) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0, Random random0) {
    }

    public static final UIntProgression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntProgression uIntProgression0) {
    }

    public static final UIntProgression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntProgression uIntProgression0, int v) {
    }

    public static final ULongProgression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongProgression uLongProgression0) {
    }

    public static final ULongProgression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongProgression uLongProgression0, long v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0, byte b) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0, long v) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0, UInt uInt0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIntRange uIntRange0, short v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0, byte b) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0, int v) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0, ULong uLong0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(uLongRange0, "$this$contains");
        return uLong0 != null && (uLongRange0.bu(uLong0.eos()));
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongRange uLongRange0, short v) {
    }

    public static final UIntProgression eC(int v, int v1) {
    }

    public static final UIntRange eD(int v, int v1) {
    }

    public static final int eE(int v, int v1) {
    }

    public static final int eF(int v, int v1) {
    }
}

