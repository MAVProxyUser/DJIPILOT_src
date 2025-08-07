package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class SHA256Digest extends GeneralDigest implements EncodableDigest {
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
        SHA256Digest.K = new int[]{0x428A2F98, 0x71374491, 0xB5C0FBCF, 0xE9B5DBA5, 0x3956C25B, 0x59F111F1, 0x923F82A4, -1424204075, 0xD807AA98, 310598401, 607225278, 0x550C7DC3, 1925078388, 0x80DEB1FE, -1680079193, 0xC19BF174, 0xE49B69C1, 0xEFBE4786, 0xFC19DC6, 604807628, 0x2DE92C6F, 1249150122, 0x5CB0A9DC, 0x76F988DA, -1740746414, 0xA831C66D, 0xB00327C8, 0xBF597FC7, 0xC6E00BF3, -710438585, 0x6CA6351, 0x14292967, 666307205, 0x2E1B2138, 0x4D2C6DFC, 0x53380D13, 1695183700, 0x766A0ABB, -2117940946, -1838011259, 0xA2BFE8A1, 0xA81A664B, 0xC24B8B70, -949202525, -778901479, 0xD6990624, -200395387, 0x106AA070, 430227734, 0x1E376C08, 659060556, 0x34B0BCB5, 0x391C0CB3, 0x4ED8AA4A, 1537002063, 0x682E6FF3, 0x748F82EE, 2024104815, -2067236844, 0x8CC70208, 0x90BEFFFA, 0xA4506CEB, 0xBEF9A3F7, 0xC67178F2};
    }

    public SHA256Digest() {
    }

    public SHA256Digest(SHA256Digest sHA256Digest0) {
    }

    public SHA256Digest(byte[] arr_b) {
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
    }

    private int Theta1(int v) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(SHA256Digest sHA256Digest0) {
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
        if(this.xOff > 14) {
            this.processBlock();
        }
        int[] arr_v = this.X;
        arr_v[14] = (int)(v >>> 0x20);
        arr_v[15] = (int)v;
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
        this.copyIn(((SHA256Digest)memoable0));
    }
}

