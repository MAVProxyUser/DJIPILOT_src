package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;

public abstract class GOST3411_2012Digest implements ExtendedDigest, Memoable {
    private static final byte[][] C;
    private final byte[] IV;
    private final byte[] Ki;
    private final byte[] N;
    private final byte[] Sigma;
    private static final long[][] T;
    private static final byte[] Zero;
    private int bOff;
    private final byte[] block;
    private final byte[] h;
    private final byte[] m;
    private final byte[] tmp;

    static {
    }

    public GOST3411_2012Digest(byte[] arr_b) {
        this.IV = new byte[0x40];
        this.N = new byte[0x40];
        this.Sigma = new byte[0x40];
        this.Ki = new byte[0x40];
        this.m = new byte[0x40];
        this.h = new byte[0x40];
        this.tmp = new byte[0x40];
        this.block = new byte[0x40];
        this.bOff = 0x40;
        System.arraycopy(arr_b, 0, this.IV, 0, 0x40);
        System.arraycopy(arr_b, 0, this.h, 0, 0x40);
    }

    private void E(byte[] arr_b, byte[] arr_b1) {
    }

    private void F(byte[] arr_b) {
    }

    private void addMod512(byte[] arr_b, int v) {
    }

    private void addMod512(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public abstract Memoable copy();

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
        int v1 = 0x40 - this.bOff;
        for(int v2 = 0; v2 != 0x40 - v1; ++v2) {
            this.m[v2] = 0;
        }
        byte[] arr_b1 = this.m;
        arr_b1[0x3F - v1] = 1;
        int v3 = this.bOff;
        if(v3 != 0x40) {
            System.arraycopy(this.block, v3, arr_b1, 0x40 - v1, v1);
        }
        this.g_N(this.h, this.N, this.m);
        this.addMod512(this.N, v1 * 8);
        this.addMod512(this.Sigma, this.m);
        this.g_N(this.h, GOST3411_2012Digest.Zero, this.N);
        this.g_N(this.h, GOST3411_2012Digest.Zero, this.Sigma);
        this.reverse(this.h, this.tmp);
        System.arraycopy(this.tmp, 0, arr_b, v, 0x40);
        this.reset();
        return 0x40;
    }

    private void g_N(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public abstract String getAlgorithmName();

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 0x40;
    }

    @Override  // org.bouncycastle.crypto.Digest
    public abstract int getDigestSize();

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private void reverse(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
        byte[] arr_b = this.block;
        int v = this.bOff - 1;
        this.bOff = v;
        arr_b[v] = b;
        if(this.bOff == 0) {
            this.g_N(this.h, this.N, arr_b);
            this.addMod512(this.N, 0x200);
            this.addMod512(this.Sigma, this.block);
            this.bOff = 0x40;
        }
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }

    private void xor512(byte[] arr_b, byte[] arr_b1) {
    }
}

