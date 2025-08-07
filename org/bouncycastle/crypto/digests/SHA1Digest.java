package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int[] X;
    private static final int Y1;
    private static final int Y2;
    private static final int Y3;
    private static final int Y4;
    private int xOff;

    public SHA1Digest() {
    }

    public SHA1Digest(SHA1Digest sHA1Digest0) {
    }

    public SHA1Digest(byte[] arr_b) {
        super(arr_b);
        this.X = new int[80];
        this.H1 = Pack.bigEndianToInt(arr_b, 16);
        this.H2 = Pack.bigEndianToInt(arr_b, 20);
        this.H3 = Pack.bigEndianToInt(arr_b, 24);
        this.H4 = Pack.bigEndianToInt(arr_b, 28);
        this.H5 = Pack.bigEndianToInt(arr_b, 0x20);
        this.xOff = Pack.bigEndianToInt(arr_b, 36);
        for(int v = 0; v != this.xOff; ++v) {
            this.X[v] = Pack.bigEndianToInt(arr_b, v * 4 + 40);
        }
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(SHA1Digest sHA1Digest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private int f(int v, int v1, int v2) {
    }

    private int g(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override  // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
    }

    private int h(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] arr_b, int v) {
        int v1 = v + 2;
        int v2 = this.xOff;
        this.X[v2] = arr_b[v1 + 1] & 0xFF | (arr_b[v] << 24 | (arr_b[v + 1] & 0xFF) << 16 | (arr_b[v1] & 0xFF) << 8);
        this.xOff = v2 + 1;
        if(v2 + 1 == 16) {
            this.processBlock();
        }
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }
}

