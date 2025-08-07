package com.vividsolutions.jts.precision;

public class CommonBits {
    private boolean hle;
    private long iKA;
    private int iKy;
    private long iKz;

    public CommonBits() {
        this.hle = true;
        this.iKy = 53;
        this.iKz = 0L;
    }

    public static long Mm(long v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
        int v2 = 0;
        for(int v3 = 52; v3 >= 0; --v3) {
            if(CommonBits.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v3) != CommonBits.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, v3)) {
                return v2;
            }
            ++v2;
        }
        return 52;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1) {
        return (v & 1L << v1) == 0L ? 0 : 1;
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1) {
        return v & ~((1L << v1) - 1L);
    }

    public void add(double f) {
        long v = Double.doubleToLongBits(f);
        if(this.hle) {
            this.iKz = v;
            this.iKA = this.iKz >> 52;
            this.hle = false;
            return;
        }
        if(v >> 52 != this.iKA) {
            this.iKz = 0L;
            return;
        }
        this.iKy = CommonBits.Wwwwwwwwwwwwwwwwwwwwwwwww(this.iKz, v);
        this.iKz = CommonBits.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iKz, 52 - this.iKy);
    }

    public double cLb() {
    }

    public String toString(long v) {
    }
}

