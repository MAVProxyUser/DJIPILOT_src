package org.bouncycastle.crypto.params;

public class GOST3410ValidationParameters {
    private int c;
    private long cL;
    private int x0;
    private long x0L;

    public GOST3410ValidationParameters(int v, int v1) {
    }

    public GOST3410ValidationParameters(long v, long v1) {
        this.x0L = v;
        this.cL = v1;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getC() {
    }

    public long getCL() {
    }

    public int getX0() {
    }

    public long getX0L() {
    }

    @Override
    public int hashCode() {
    }
}

