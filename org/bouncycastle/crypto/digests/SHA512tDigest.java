package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.MemoableResetException;
import org.bouncycastle.util.Pack;

public class SHA512tDigest extends LongDigest {
    private long H1t;
    private long H2t;
    private long H3t;
    private long H4t;
    private long H5t;
    private long H6t;
    private long H7t;
    private long H8t;
    private int digestLength;

    public SHA512tDigest(int v) {
    }

    public SHA512tDigest(SHA512tDigest sHA512tDigest0) {
    }

    public SHA512tDigest(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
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
        int v = this.getEncodedStateSize();
        byte[] arr_b = new byte[v + 4];
        this.populateState(arr_b);
        Pack.intToBigEndian(this.digestLength * 8, arr_b, v);
        return arr_b;
    }

    private static void intToBigEndian(int v, byte[] arr_b, int v1, int v2) {
    }

    private static void longToBigEndian(long v, byte[] arr_b, int v1, int v2) {
    }

    private static int readDigestLength(byte[] arr_b) {
        return Pack.bigEndianToInt(arr_b, arr_b.length - 4);
    }

    @Override  // org.bouncycastle.crypto.digests.LongDigest
    public void reset() {
        super.reset();
        this.H1 = this.H1t;
        this.H2 = this.H2t;
        this.H3 = this.H3t;
        this.H4 = this.H4t;
        this.H5 = this.H5t;
        this.H6 = this.H6t;
        this.H7 = this.H7t;
        this.H8 = this.H8t;
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
        if(this.digestLength == ((SHA512tDigest)memoable0).digestLength) {
            super.copyIn(((SHA512tDigest)memoable0));
            this.H1t = ((SHA512tDigest)memoable0).H1t;
            this.H2t = ((SHA512tDigest)memoable0).H2t;
            this.H3t = ((SHA512tDigest)memoable0).H3t;
            this.H4t = ((SHA512tDigest)memoable0).H4t;
            this.H5t = ((SHA512tDigest)memoable0).H5t;
            this.H6t = ((SHA512tDigest)memoable0).H6t;
            this.H7t = ((SHA512tDigest)memoable0).H7t;
            this.H8t = ((SHA512tDigest)memoable0).H8t;
            return;
        }
        throw new MemoableResetException("digestLength inappropriate in other");
    }

    private void tIvGenerate(int v) {
        this.H1 = 0xCFAC43C256196CADL;
        this.H2 = 0x1EC20B20216F029EL;
        this.H3 = 0x99CB56D75B315D8EL;
        this.H4 = 0xEA509FFAB89354L;
        this.H5 = 0xF4ABF7DA08432774L;
        this.H6 = 0x3EA0CD298E9BC9BAL;
        this.H7 = 0xBA267C0E5EE418CEL;
        this.H8 = 0xFE4568BCB6DB84DCL;
        this.update(83);
        this.update(72);
        this.update(65);
        this.update(45);
        this.update(53);
        this.update(49);
        this.update(50);
        this.update(0x2F);
        if(v > 100) {
            this.update(((byte)(v / 100 + 0x30)));
            v %= 100;
            goto label_21;
        }
        else if(v > 10) {
        label_21:
            this.update(((byte)(v / 10 + 0x30)));
            v %= 10;
        }
        this.update(((byte)(v + 0x30)));
        this.finish();
        this.H1t = this.H1;
        this.H2t = this.H2;
        this.H3t = this.H3;
        this.H4t = this.H4;
        this.H5t = this.H5;
        this.H6t = this.H6;
        this.H7t = this.H7;
        this.H8t = this.H8;
    }
}

