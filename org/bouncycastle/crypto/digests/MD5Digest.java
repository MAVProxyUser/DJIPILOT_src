package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

public class MD5Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private static final int S11;
    private static final int S12;
    private static final int S13;
    private static final int S14;
    private static final int S21;
    private static final int S22;
    private static final int S23;
    private static final int S24;
    private static final int S31;
    private static final int S32;
    private static final int S33;
    private static final int S34;
    private static final int S41;
    private static final int S42;
    private static final int S43;
    private static final int S44;
    private int[] X;
    private int xOff;

    public MD5Digest() {
    }

    public MD5Digest(MD5Digest mD5Digest0) {
    }

    public MD5Digest(byte[] arr_b) {
        super(arr_b);
        this.X = new int[16];
        this.H1 = Pack.bigEndianToInt(arr_b, 16);
        this.H2 = Pack.bigEndianToInt(arr_b, 20);
        this.H3 = Pack.bigEndianToInt(arr_b, 24);
        this.H4 = Pack.bigEndianToInt(arr_b, 28);
        this.xOff = Pack.bigEndianToInt(arr_b, 0x20);
        for(int v = 0; v != this.xOff; ++v) {
            this.X[v] = Pack.bigEndianToInt(arr_b, v * 4 + 36);
        }
    }

    private int F(int v, int v1, int v2) {
    }

    private int G(int v, int v1, int v2) {
        return v & v2 | v1 & ~v2;
    }

    private int H(int v, int v1, int v2) {
        return v ^ v1 ^ v2;
    }

    private int K(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new MD5Digest(this);
    }

    private void copyIn(MD5Digest mD5Digest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    @Override  // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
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

    private int rotateLeft(int v, int v1) {
    }

    private void unpackWord(int v, byte[] arr_b, int v1) {
    }
}

