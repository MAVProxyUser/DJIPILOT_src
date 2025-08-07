package com.vividsolutions.jts.index.quadtree;

public class DoubleBits {
    public static final int iEZ;
    private long iFa;
    private double x;

    public DoubleBits(double f) {
    }

    public static double DP(int v) {
        if(v <= 0x3FF && v >= 0xFFFFFC02) {
            return Double.longBitsToDouble(((long)(v + 0x3FF)) << 52);
        }
        throw new IllegalArgumentException("Exponent out of bounds");
    }

    public void DQ(int v) {
        this.iFa &= ~((1L << v) - 1L);
    }

    public static String IIllll(double f) {
    }

    public static double IIlllll(double f) {
        DoubleBits doubleBits0 = new DoubleBits(f);
        doubleBits0.DQ(52);
        return doubleBits0.getDouble();
    }

    public static int IIllllll(double f) {
    }

    public static double Illlllllllllllllll(double f, double f1) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoubleBits doubleBits0) {
    }

    public int cHK() {
        return ((int)(this.iFa >> 52)) & 0x7FF;
    }

    public int cHL() {
    }

    public int getBit(int v) {
    }

    public double getDouble() {
        return Double.longBitsToDouble(this.iFa);
    }

    @Override
    public String toString() {
    }
}

