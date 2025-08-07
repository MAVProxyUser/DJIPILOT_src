package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

public class SHA224Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int H8;
    static final int[] K;
    private int[] X;
    private int xOff;

    static {
    }

    public SHA224Digest() {
    }

    public SHA224Digest(SHA224Digest sHA224Digest0) {
        super(sHA224Digest0);
        this.X = new int[0x40];
        this.doCopy(sHA224Digest0);
    }

    public SHA224Digest(byte[] arr_b) {
    }

    private int Ch(int v, int v1, int v2) {
    }

    private int Maj(int v, int v1, int v2) {
    }

    private int Sum0(int v) {
    }

    private int Sum1(int v) {
    }

    private int Theta0(int v) {
        return v >>> 3 ^ ((v >>> 7 | v << 25) ^ (v >>> 18 | v << 14));
    }

    private int Theta1(int v) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA224Digest(this);
    }

    private void doCopy(SHA224Digest sHA224Digest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
        this.finish();
        Pack.intToBigEndian(this.H1, arr_b, v);
        Pack.intToBigEndian(this.H2, arr_b, v + 4);
        Pack.intToBigEndian(this.H3, arr_b, v + 8);
        Pack.intToBigEndian(this.H4, arr_b, v + 12);
        Pack.intToBigEndian(this.H5, arr_b, v + 16);
        Pack.intToBigEndian(this.H6, arr_b, v + 20);
        Pack.intToBigEndian(this.H7, arr_b, v + 24);
        this.reset();
        return 28;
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
        if(this.xOff > 14) {
            this.processBlock();
        }
        int[] arr_v = this.X;
        arr_v[14] = (int)(v >>> 0x20);
        arr_v[15] = (int)v;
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
        this.doCopy(((SHA224Digest)memoable0));
    }
}

