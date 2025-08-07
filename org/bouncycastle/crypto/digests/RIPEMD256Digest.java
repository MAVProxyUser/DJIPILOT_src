package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class RIPEMD256Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int[] X;
    private int xOff;

    public RIPEMD256Digest() {
    }

    public RIPEMD256Digest(RIPEMD256Digest rIPEMD256Digest0) {
    }

    private int F1(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int F2(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int F3(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int F4(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF1(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF2(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF3(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF4(int v, int v1, int v2, int v3, int v4, int v5) {
        return this.RL(v + this.f4(v1, v2, v3) + v4 + 0x50A28BE6, v5);
    }

    private int RL(int v, int v1) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(RIPEMD256Digest rIPEMD256Digest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private int f1(int v, int v1, int v2) {
    }

    private int f2(int v, int v1, int v2) {
        return ~v & v2 | v1 & v;
    }

    private int f3(int v, int v1, int v2) {
    }

    private int f4(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] arr_b, int v) {
        int v1 = this.xOff;
        this.xOff = v1 + 1;
        this.X[v1] = (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
        if(this.xOff == 16) {
            this.processBlock();
        }
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private void unpackWord(int v, byte[] arr_b, int v1) {
    }
}

