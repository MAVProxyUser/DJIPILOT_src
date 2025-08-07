package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.UIntRange;

public final class UInt implements Comparable {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    public static final int MAX_VALUE;
    public static final int MIN_VALUE;
    private final int data;
    public static final int nvM;
    public static final int nvN;
    public static final Companion nvR;

    static {
    }

    private UInt(int v) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwww(int v, Object object0) {
        return ((object0 instanceof UInt)) && v == ((UInt)object0).eoo();
    }

    private static final long Wwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
        return ULong.br(ULong.br(((long)v) & 0xFFFFFFFFL) + v1);
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
        return UnsignedKt.dY(v, UInt.Xq(v1 & 0xFFFF));
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
        return UnsignedKt.dY(v, UInt.Xq(b & 0xFF));
    }

    private int Xb(int v) {
    }

    private static final int Xc(int v) {
    }

    private static final int Xd(int v) {
        return UInt.Xq(v - 1);
    }

    private static final int Xe(int v) {
        return UInt.Xq(~v);
    }

    private static final byte Xf(int v) {
    }

    private static final short Xg(int v) {
    }

    private static final int Xh(int v) {
    }

    private static final long Xi(int v) {
    }

    private static final byte Xj(int v) {
    }

    private static final short Xk(int v) {
    }

    private static final int Xl(int v) {
    }

    private static final long Xm(int v) {
    }

    private static final float Xn(int v) {
    }

    private static final double Xo(int v) {
    }

    public static String Xp(int v) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static int Xq(int v) {
    }

    public static final UInt Xr(int v) {
        return new UInt(v);
    }

    public static int Xs(int v) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    private static int dJ(int v, int v1) {
        return UnsignedKt.dY(v, v1);
    }

    private static final int dK(int v, int v1) {
        return UInt.Xq(v + v1);
    }

    private static final int dL(int v, int v1) {
    }

    private static final int dM(int v, int v1) {
    }

    private static final int dN(int v, int v1) {
    }

    private static final int dO(int v, int v1) {
    }

    private static final UIntRange dP(int v, int v1) {
    }

    private static final int dQ(int v, int v1) {
    }

    private static final int dR(int v, int v1) {
    }

    private static final int dS(int v, int v1) {
        return UInt.Xq(v & v1);
    }

    private static final int dT(int v, int v1) {
        return UInt.Xq(v | v1);
    }

    private static final int dU(int v, int v1) {
        return UInt.Xq(v ^ v1);
    }

    public static final boolean dV(int v, int v1) {
        return v == v1;
    }

    public static void eoh() {
    }

    public final int eoo() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return UInt.Xs(this.data);
    }

    @Override
    public String toString() {
        return UInt.Xp(this.data);
    }
}

