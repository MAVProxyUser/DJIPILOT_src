package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class RIPEMD320Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int H8;
    private int H9;
    private int[] X;
    private int xOff;

    public RIPEMD320Digest() {
        this.X = new int[16];
        this.reset();
    }

    public RIPEMD320Digest(RIPEMD320Digest rIPEMD320Digest0) {
        super(rIPEMD320Digest0);
        this.X = new int[16];
        this.doCopy(rIPEMD320Digest0);
    }

    private int RL(int v, int v1) {
        return v >>> 0x20 - v1 | v << v1;
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void doCopy(RIPEMD320Digest rIPEMD320Digest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private int f1(int v, int v1, int v2) {
    }

    private int f2(int v, int v1, int v2) {
    }

    private int f3(int v, int v1, int v2) {
    }

    private int f4(int v, int v1, int v2) {
    }

    private int f5(int v, int v1, int v2) {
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

